package by.kufar.dto;

import java.time.LocalDateTime;

public record UserResponse(Long id, String login, String email, String firstName, String lastName,
                           String phone, String city, String about, LocalDateTime createdAt) {}
