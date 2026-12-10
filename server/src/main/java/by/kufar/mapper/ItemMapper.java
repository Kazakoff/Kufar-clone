package by.kufar.mapper;

import by.kufar.dto.ItemCreateRequest;
import by.kufar.dto.ItemResponse;
import by.kufar.model.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
/**
 * MapStruct-мэппер для преобразования сущности Item в DTO и обратно.
 * Мэппер не должен раскрывать сущности JPA клиенту и централизует правила построения ответа.
 */
public interface ItemMapper {
    // Для JSON формируется ссылка на эндпоинт изображения; сам массив байтов не отдается в ответе.
    @Mapping(target = "imageUrl", expression = "java(\"/api/items/\" + item.getId() + \"/image\")")
    @Mapping(target = "hasImage", expression = "java(item.getImage() != null && item.getImage().length > 0)")
    @Mapping(target = "sellerId", source = "seller.id")
    @Mapping(target = "sellerLogin", source = "seller.login")
    @Mapping(target = "sellerCity", source = "seller.city")
    ItemResponse toResponse(Item item);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "image", ignore = true)
    @Mapping(target = "imageContentType", ignore = true)
    @Mapping(target = "seller", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Item toEntity(ItemCreateRequest request);
}
