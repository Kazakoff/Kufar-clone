package by.kufar.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Входной DTO регистрации.
 * Аннотации задают формат и размер данных до сохранения в БД.
 * Необязательные профилирующие поля имеют nullable-поведение или нулевую длину в зависимости от данных клиента.
 */
public record RegisterRequest(
        @NotBlank @Size(max = 50) String login,
        @NotBlank @Size(min = 6, max = 100) String password,
        @Email @Size(max = 254) String email,
        @Size(max = 100) String firstName,
        @Size(max = 100) String lastName,
        @Size(max = 40) String phone,
        @Size(max = 100) String city,
        @Size(max = 2000) String about) {}
