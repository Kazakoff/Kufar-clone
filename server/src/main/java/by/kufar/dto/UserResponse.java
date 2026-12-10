package by.kufar.dto;

import java.time.LocalDateTime;

/**
 * Публичная модель пользователя.
 * Исключает пароль и служебные поля авторизации; используется в REST-ответах вместо сущности AppUser.
 */
public record UserResponse(Long id, String login, String email, String firstName, String lastName,
                           String phone, String city, String about, LocalDateTime createdAt) {}
