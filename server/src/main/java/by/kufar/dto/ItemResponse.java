package by.kufar.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// Публичный ответ API для объявления; entity-сущность с JPA-связями не возвращается напрямую.
public record ItemResponse(Long id, String title, String description, BigDecimal price, String city,
                           String imageUrl, boolean hasImage, LocalDateTime createdAt,
                           Long sellerId, String sellerLogin, String sellerCity) {}
