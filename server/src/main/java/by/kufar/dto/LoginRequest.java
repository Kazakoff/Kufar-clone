package by.kufar.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Входной DTO запроса аутентификации.
 * Оба поля обязательны: пустые значения должны отклоняться до обращения к базе данных.
 */
public record LoginRequest(@NotBlank String login, @NotBlank String password) {}
