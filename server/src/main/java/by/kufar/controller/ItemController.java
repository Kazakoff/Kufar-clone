package by.kufar.controller;

import by.kufar.dto.ItemCreateRequest;
import by.kufar.dto.ItemResponse;
import by.kufar.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
/**
 * REST-контроллер объявлений.
 * HTTP-контроллер не должен выполнять сложную логику: он проверяет входные
 * параметры на минимальном уровне и передает работу в ItemService.
 */
public class ItemController {
    private final ItemService items;
    public ItemController(ItemService items) { this.items = items; }

    /**
     * Возвращает список объявлений с необязательной фильтрацией и сортировкой.
     * Параметр sortBy задает поле БД, а direction - порядок asc или desc.
     * Самые сложные проверки выполняются в сервисе, поэтому контроллер остается простым.
     */
    @GetMapping
    public List<ItemResponse> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Long sellerId,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        return items.search(keyword, city, sellerId, sortBy, direction);
    }

    @GetMapping("/{id}")
    public ItemResponse get(@PathVariable Long id) { return items.get(id); }

    // Изображение отдается отдельным HTTP-ответом и кэшируется клиентом на один день.
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> image(@PathVariable Long id) {
        var item = items.find(id);
        if (item.getImage() == null || item.getImage().length == 0)
            return ResponseEntity.notFound().build();
        MediaType type = MediaType.parseMediaType(item.getImageContentType());
        return ResponseEntity.ok().contentType(type)
                .cacheControl(CacheControl.maxAge(java.time.Duration.ofDays(1)).cachePublic())
                .body(item.getImage());
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    public ItemResponse create(@Valid @ModelAttribute ItemCreateRequest request, Authentication authentication) {
        // Principal содержит идентификатор пользователя, извлеченный JwtFilter из JWT-токена.
        return items.create(request, ((Number) authentication.getPrincipal()).longValue());
    }
}
