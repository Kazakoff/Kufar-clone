package by.kufar.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Выходной DTO объявления.
 * Record описывает неизменяемую структуру JSON-ответа.
 * Entity не возвращается напрямую, поэтому в ответе не раскрываются служебные поля JPA.
 */
public record ItemResponse(Long id, String title, String description, BigDecimal price, String city,
                           String imageUrl, boolean hasImage, LocalDateTime createdAt,
                           Long sellerId, String sellerLogin, String sellerCity) {}
