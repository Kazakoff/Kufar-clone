-- Начальные данные загружаются после создания схемы благодаря defer-datasource-initialization.
-- Пароль тестовых пользователей закодирован BCrypt; используемое значение совпадает у обоих аккаунтов.
INSERT INTO app_user (login, password, email, first_name, last_name, phone, city, about, role, created_at)
VALUES
('user1', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'user1@example.com', 'Иван', 'Иванов', '+375291111111', 'Минск', 'Люблю находить полезные вещи.', 'USER', now()),
('user2', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'user2@example.com', 'Анна', 'Петрова', '+375292222222', 'Гомель', 'Продаю хорошие вещи.', 'USER', now());

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Велосипед', 'Горный велосипед, 21 скорость', 350, 'Минск',
       decode('iVBORw0KGgoAAAANSUhEUgAAALQAAAB4CAIAAADUhU+qAAADXElEQVR42u3dQW7cMAyFYR6ny6677sFynV4lQJET5ApFj5ABAgQBMvHYEkk9Uj/wdinGLvWZI8uJbK///hNyN0YJCDgIOAg4CDgIOAg4CDgIOAg4CDgIAQcBBwEHAQcBBwEHAQcBBwEHAQch4CDgIOAg4CDgIOAg4CDgIOAg4CAEHAQcBBwEHFH5+ev3LdQBHHdYfA41sX0G+2rAYbDABzgWy6iI0pARPUJ1+xadQ6tngEMXh5pUcEgQEcRK58jIj6c/3w3A7UcfAcd2ON4H/phFtA/uVnRlfOSARQ6RAyisc6yUcSng6IxjRsaSWQg4KsmIIwKOJjIifICjjwx3IuBQlKEzUS3hQwvHTIHOj6tCC/kOhxQRW+jAcVHo0nAqfMWUWC01cRZnCjQwkGtnIVUW1K0Ei4MCjY2f47xkeQXK43D8HZzPBZoZOd9566oK1MZx9T98/h9PDpj7BCW/AtFEbKGMmQ9x6fYRE9iIiecqH7ZExuSnec0DguawJytwtTL5PixZxvzHOs4QHaexX/OwAmP1yfRhaTIy10DjfFwiclwB96/aAjgKyRjDMdZC3AuV4CMDR46M4QNF3O/M3Mjo/H2vtZExfLiZVjS5FjJ/9Yf6iMWRLCO/eUy2EJevhho4IhQP3BTk4xhuIRE4HH2Ycts4WWWX40bfG9/92IhFIEUc7n5nrr8lOE4u0D1cC9GZ6plm25j88l6I4yoR5eZhgm3DZdqf7GPg6Y9+8zC1tuG1ZrAWx8yEeriAzXHMrIGunZYeHB0csQPTOOBAxjUcY8+JeuLYVoavD3CAoxQOZAThWO6DzqHoQ0EGOMDB3UodIjO/1bb7ItgO0XkqLrd8XvQcWlYAHOAo9VSWE2j1VJYLt2UFrMGlI7LVSb8KWINLR2dnrWYVsOqXjtS2a80qYNUvHbUN+TpVwEpfOoK7NXaqgNWtjuw+nm0qUOmv7POPsnkFrGJ19Lf/7VGBejv7VNk4vEEFSu4JVuW90dUrUHU3wSpvFC9dgcL7kFZ51zz7kHoWqA2L6hUov/f5hkTSzrbDWxP2IZJ8nk3et9KeyJIz7POmpjZidE7GNh8MAg4CDqKD4+/LM9HPAhwUvb0POgcymHMQcBBwEHAQcBBwEHAQcBBwEHAQ8iVvmH6Pt+ydvEEAAAAASUVORK5CYII=', 'base64'),
       'image/png', id, now()
FROM app_user WHERE login = 'user1';

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Настольная лампа', 'Лампа в отличном состоянии', 45, 'Борисов',
       decode('iVBORw0KGgoAAAANSUhEUgAAALQAAAB4CAIAAADUhU+qAAACeElEQVR42u3dQYoTQRiG4T6SS3E95/IUHsVTCDJ7YU4gMpsBcTa6CIhkQhxNdVf93//Au+6Q7ofqrmqS2p6+PUgX25wCwSE4BIfgEByCQ3AIDsEhOCQ4BIfgEByCQ3AIDsEhOIr19f3bI4ODjF4+4ICjE44pMiJ9wAFHGxwTZeT5gAOOHjimywjzsZHBBxxwdMWxlIwYH91xPD9/vx4cfYeN/XAE+IADjlwcNz4Z7Iqjug844AjFcfuc4ozCz8ePY3GU9rE1n77+NvGyUTjq+tisbVyUcar5msfWXMYxOIr6gAOOIBxv3t0N7IqMU2M/Do4yMv7qY4+Pg6OMjONxFPJh5DByeOb4dx/NZfg55Lm2MxN+Dpn5xX58+XBkcMABBxl8wAFHOxxTZET6gAMOOOCAY6KMPB9wwNEDx3QZYT7ggKMBjkVkJPmAAw444GiLYykZMT7ggCMax4IyMnzAAQcccDTEsayMAB9wwBGKY3EZ1X3AAUcijhIySvuAAw444OiDo5CMuj7ggCMLRzkZRX3AAQcccHTAUVRGRR9wwJGCo7SMcj7ggCMCR4CMWj7ggAMOOIJxxMgo5AMOOIrjCJNRxYd/MH6I+TdqOOCAAw444IADDjjW6zVb813B0WHD+kY4/mPfxhtxBFvZMu4LN+7rOUrG2THhmPysMGTT1z1w/HlkOKrKuOhj+JHhmDC/GHgVTxdy+AHrzn1Cdocce0X3u1XBMXNlYk0TRo5VfBxsJXJH2ZDZythef7GD9xpOW+dYM+scoMS+jsl/8YYCHMMkOQljcHy+/6T1m4DDSY/3YeQgwzOH4BAcgkNwCA7BITgEh+CQXvQLaJ1OwQmzD00AAAAASUVORK5CYII=', 'base64'),
       'image/png', id, now() - interval '1 day'
FROM app_user WHERE login = 'user1';

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Кофемашина', 'Домашняя кофемашина, всё работает', 220, 'Гомель',
       decode('iVBORw0KGgoAAAANSUhEUgAAALQAAAB4CAIAAADUhU+qAAAB3UlEQVR42u3coQrCQBzAYR9JMAhWxWCx+Qw2q89hM/k+gojFZhEEm1EwaZKx3USm0+32wS850/FxHP9jax0vJylYyxIIDsEhOASH4BAcgkNwCA7BIcEhOASH4BAcgkNwCI5S6/ZHcQcHHHDAAQcccMABBxxwRIZjMp3VKzjggAMOOOCAAw444PhJ59UYDjjSJrLBAUdYRsoHHHDAAQcccHwoI+kDDjuHnQMOOOCAAw5zDjhMSOFwtwIHHHDAAQcccMABBxxwwAEHHHDAAQcccMABh3dlvSsLx5vNF8v/BgcccMABBxxl42j3BnA4kAZYJIOjWjh2h315wQFHQRwpGUEfcMABBxxwwAEHHHDAAQcccMCRi+N2u34rOGKbkH4RR7HxKBxwwAEHHHDA0axb2emwU6wPr2ThgAMOOOCAAw444IADDjjggKNOON4fosABBxxwvMQR/B0OOK55T+FoBI6kj7ydI/sHOODI9QFHU3A8ibw+hCZ9wOHjLek5x0OGOQcchmBwwAEHHHDAAQccDcERvBQtKThq1i9xRLmAcMABBxxwwAEHHHDAAYfgEByCQ3AIDgkOwSE4VFkcm+1a1e8POCx69D7sHGQ4cwgOwSE4BIfgEByCQ3AIDinTHROZe5ccAdTTAAAAAElFTkSuQmCC', 'base64'),
       'image/png', id, now() - interval '2 days'
FROM app_user WHERE login = 'user2';

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Книжная полка', 'Компактная полка для книг', 60, 'Могилёв',
       decode('iVBORw0KGgoAAAANSUhEUgAAALQAAAB4CAIAAADUhU+qAAAB5UlEQVR42u3dMWoCQRSA4T1SbK0DChbaewIrTyCksbVImy4XSOsZJCFHSBWwS5XeVnAGZtnnbDb7wX+AYf3QmeUNNj/nXylZ4xEIDsEhOASH4BAcgkNwCA7BIcEhOASH4BAcgkNwCA7BEdnTcqK2wSE4fNhwwAEHHHDAAUcvOL6Oe10HBxxwjA/HYveSDI6qON7X82RwwBGGY3XYJoMDDjiGhqPkEdfH8bx5TQYHHAE4StYMRyUc32+zZHDAAQcccMABBxxwwAEHHHDAAQcccMABBxxwwAEHHHDAAQccriYIDsEBBxxwwAFHrtwWGI6qOHKnDDhcTQi7UtB9Xrzt4dn0ORxw3AdH7MurKBxRr93ggCOx8pI1w1EJR+wdNTjggAMOOOCAAw444IADDjjggAMOOOCAAw444IADDjjggAMOM6QGjOGAA47hlfshg6MqjtxeAQ44wnDEXiaAAw44+jvK1vl/grbz4lGHZ9PncCRWXrJmOCrhiL1pAgcccMABBxxwwAEHHHDAAQcccMABBxxwwAEHHHDAAQcccMBhhtSAMRxwwCE4BAcccMABR1kP00fFBofgEByCAw444IBDo60Tjo/Pk/5+PeDw0P+9D98cZNhzCA7BITgEh+AQHIJDcAgO6aYL66DNnE1/bukAAAAASUVORK5CYII=', 'base64'),
       'image/png', id, now() - interval '3 days'
FROM app_user WHERE login = 'user2';
