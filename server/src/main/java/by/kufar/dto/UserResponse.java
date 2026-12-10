package by.kufar.dto;

import java.time.LocalDateTime;

// Безопасная публичная модель пользователя: пароль и служебная роль не включены в ответ.
public record UserResponse(Long id, String login, String email, String firstName, String lastName,
                           String phone, String city, String about, LocalDateTime createdAt) {}
