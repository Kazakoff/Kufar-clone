package by.kufar.mapper;

import by.kufar.dto.RegisterRequest;
import by.kufar.dto.UserResponse;
import by.kufar.model.AppUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
/**
 * MapStruct-мэппер регистрации и вывода данных пользователя.
 * Компонент создается Spring и может автоматически внедряться в сервисы.
 */
public interface UserMapper {
    // При регистрации игнорируются поля, которые сервер должен создать сам.
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    AppUser toEntity(RegisterRequest request);
    UserResponse toResponse(AppUser user);
}
