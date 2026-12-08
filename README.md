# Kufar clone — учебная доска объявлений

Минимальное приложение объявлений на Java 17, Spring Boot, React и PostgreSQL. Фото одного объявления хранится непосредственно в PostgreSQL в колонке `bytea`; файловое хранилище и внешние ссылки на изображения не используются.

## Запуск

Требуется Docker Compose:

```bash
docker compose up --build
```

- Фронтенд: http://localhost
- API: http://localhost:8080/api
- Тестовые пользователи: `user1 / password`, `user2 / password`
- Фото: до 2 МБ, jpeg/png/webp/gif

Для локальной разработки frontend запускается из `client` командой `npm install && npm run dev`; backend — из `server` командой `mvn spring-boot:run` при доступной PostgreSQL на localhost:5432.

## Примеры API

Регистрация:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"login":"newuser","password":"secret1","email":"newuser@example.com","city":"Минск"}'
```

Вход:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"login":"user1","password":"password"}'
```

Список объявлений с фильтрами и сортировкой:

```bash
curl "http://localhost:8080/api/items?keyword=велосипед&city=Минск&sortBy=price&direction=asc"
```

Создание объявления с фото:

```bash
curl -X POST http://localhost:8080/api/items \
  -H "Authorization: Bearer <TOKEN>" \
  -F "title=Велосипед" -F "description=Горный" \
  -F "price=350" -F "city=Минск" \
  -F "image=@photo.jpg"
```

Получение фото из базы данных:

```bash
curl http://localhost:8080/api/items/1/image --output photo.jpg
```