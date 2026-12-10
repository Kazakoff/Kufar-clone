package by.kufar.dto;

// Ответ входа возвращает JWT-токен и данные пользователя для сохранения на клиенте.
public record LoginResponse(String token, UserResponse user) {}
