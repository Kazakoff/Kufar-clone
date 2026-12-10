package by.kufar.dto;

/**
 * Выходной DTO успешного входа.
 * Содержит bearer-токен для последующих защищенных запросов и публичные данные пользователя.
 */
public record LoginResponse(String token, UserResponse user) {}
