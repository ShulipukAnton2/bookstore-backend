# Приклади запитів

Запусти застосунок командою `./mvnw spring-boot:run` (або `mvn spring-boot:run`) після запуску PostgreSQL через `docker compose up -d`.

## Перша сторінка

`GET http://localhost:8080/api/books/page?page=0&size=5&sort=title,asc`

Очікується 5 карток і метадані `page: 0`, `size: 5`, `totalElements: 20`, `totalPages: 4`.

## Друга сторінка та фільтр

`GET http://localhost:8080/api/books/page?page=1&size=2&sort=title,asc&author=Автор%201`

Повертає другу сторінку книжок автора «Автор 1»; метадані відповідають кількості записів після фільтра.

## SQL-view та функція PostgreSQL

- `GET http://localhost:8080/api/books/discounted` — читає view `books_discounted` (ціна менше 200).
- `GET http://localhost:8080/api/books/count-by-author?author=Автор%201` — викликає `count_books_by_author`.

## CRUD

```http
POST http://localhost:8080/api/books
Content-Type: application/json

{"title":"Нова книга","author":"Іван Франко","price":299.90}
```

Також доступні `GET /api/books`, `GET /api/books/{id}`, `PUT /api/books/{id}` і `DELETE /api/books/{id}`.
