package by.kufar.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ItemResponse(Long id, String title, String description, BigDecimal price, String city,
                           String imageUrl, boolean hasImage, LocalDateTime createdAt,
                           Long sellerId, String sellerLogin, String sellerCity) {}
