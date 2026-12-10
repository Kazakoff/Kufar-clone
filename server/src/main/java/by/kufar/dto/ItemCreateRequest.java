package by.kufar.dto;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;

/**
 * Входной DTO создания объявления.
 * Класс предназначен только для HTTP-запроса: аннотации Jakarta Validation
 * проверяют обязательные поля и ограничения длины до вызова основного метода контроллера.
 */
public class ItemCreateRequest {
    @NotBlank @Size(max = 200)
    private String title;
    @Size(max = 4000)
    private String description;
    @NotNull @PositiveOrZero @Digits(integer = 10, fraction = 2)
    private BigDecimal price;
    @Size(max = 100)
    private String city;
    @NotNull
    private MultipartFile image;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public MultipartFile getImage() { return image; }
    public void setImage(MultipartFile image) { this.image = image; }
}
