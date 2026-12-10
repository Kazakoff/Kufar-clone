package by.kufar.dto;

import jakarta.validation.constraints.NotBlank;

// Запрос входа содержит логин и пароль в открытом виде только на транспортном уровне HTTPS.
public record LoginRequest(@NotBlank String login, @NotBlank String password) {}
