INSERT INTO app_user (login, password, email, first_name, last_name, phone, city, about, role, created_at)
VALUES
('user1', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'user1@example.com', 'Иван', 'Иванов', '+375291111111', 'Минск', 'Люблю находить полезные вещи.', 'USER', now()),
('user2', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'user2@example.com', 'Анна', 'Петрова', '+375292222222', 'Гомель', 'Продаю хорошие вещи.', 'USER', now());

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Велосипед', 'Горный велосипед, 21 скорость', 350, 'Минск',
       decode('R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7', 'base64'),
       'image/gif', id, now()
FROM app_user WHERE login = 'user1';

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Настольная лампа', 'Лампа в отличном состоянии', 45, 'Борисов',
       decode('R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7', 'base64'),
       'image/gif', id, now() - interval '1 day'
FROM app_user WHERE login = 'user1';

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Кофемашина', 'Домашняя кофемашина, всё работает', 220, 'Гомель',
       decode('R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7', 'base64'),
       'image/gif', id, now() - interval '2 days'
FROM app_user WHERE login = 'user2';

INSERT INTO item (title, description, price, city, image, image_content_type, seller_id, created_at)
SELECT 'Книжная полка', 'Компактная полка для книг', 60, 'Могилёв',
       decode('R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7', 'base64'),
       'image/gif', id, now() - interval '3 days'
FROM app_user WHERE login = 'user2';
