package by.kufar.service;

import by.kufar.dto.ItemCreateRequest;
import by.kufar.dto.ItemResponse;
import by.kufar.mapper.ItemMapper;
import by.kufar.model.Item;
import by.kufar.repository.ItemRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
/**
 * Бизнес-логика работы с объявлениями.
 * Содержит правила поиска, сортировки, загрузки изображения и привязки объявления к продавцу.
 * Репозиторий отвечает за работу с БД, а сервис определяет допустимое поведение приложения.
 */
public class ItemService {
    // Ограничения дублируют настройки загрузки и дополнительно защищают логику публикации.
    private static final long MAX_IMAGE_SIZE = 2 * 1024 * 1024;
    private static final Set<String> IMAGE_TYPES = Set.of("image/jpeg", "image/png", "image/webp", "image/gif");
    private static final Set<String> SORT_FIELDS = Set.of("createdAt", "price", "city", "title");
    private final ItemRepository items;
    private final UserService users;
    private final ItemMapper mapper;

    public ItemService(ItemRepository items, UserService users, ItemMapper mapper) {
        this.items = items;
        this.users = users;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ItemResponse> search(String keyword, String city, Long sellerId, String sortBy, String direction) {
        /*
         * Сначала проверяются параметры сортировки, которые влияют на SQL.
         * Затем загружаются объявления и строковые фильтры применяются последовательно.
         * Пустые значения keyword и city означают отсутствие соответствующего фильтра.
         */
        // Белый список полей сортировки защищает от передачи произвольного текста в JPA.
        if (!SORT_FIELDS.contains(sortBy)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported sortBy");
        if (!direction.equalsIgnoreCase("asc") && !direction.equalsIgnoreCase("desc"))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "direction must be asc or desc");
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        // JPA получает отсортированный список; далее в памяти применяются текстовые фильтры приложения.
        return items.findAll(sort).stream()
                .filter(item -> keyword == null || keyword.isBlank()
                        || contains(item.getTitle(), keyword) || contains(item.getDescription(), keyword))
                .filter(item -> city == null || city.isBlank() || contains(item.getCity(), city))
                .filter(item -> sellerId == null || item.getSeller().getId().equals(sellerId))
                .map(mapper::toResponse).toList();
    }

    private boolean contains(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT));
    }

    @Transactional(readOnly = true)
    public ItemResponse get(Long id) { return mapper.toResponse(find(id)); }

    /**
     * Возвращает сущность объявления для чтения изображения или проверки существования.
     * Не найденный идентификатор преобразуется в контролируемое исключение HTTP 404.
     */
    @Transactional(readOnly = true)
    public Item find(Long id) {
        return items.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    @Transactional
    public ItemResponse create(ItemCreateRequest request, Long userId) {
        var file = request.getImage();
        /*
         * Проверка выполняется в безопасной последовательности:
         * наличие -> размер -> MIME-тип -> чтение байтов.
         * На каждом этапе неверные данные возвращают понятную клиенту ошибку HTTP 400.
         */
        if (file == null || file.isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image is required");
        if (file.getSize() > MAX_IMAGE_SIZE) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image must be 2 MB or smaller");
        String contentType = file.getContentType();
        if (contentType == null || !IMAGE_TYPES.contains(contentType.toLowerCase(Locale.ROOT)))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image must be JPEG, PNG, WebP or GIF");
        Item item = mapper.toEntity(request);
        try {
            item.setImage(file.getBytes());
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Could not read uploaded image", ex);
        }
        item.setImageContentType(contentType.toLowerCase(Locale.ROOT));
        item.setSeller(users.getEntity(userId));
        return mapper.toResponse(items.save(item));
    }
}
