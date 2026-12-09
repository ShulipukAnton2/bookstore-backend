# Приклади запитів

## Створити курс

```http
POST http://localhost:8080/api/courses
Content-Type: application/json

{"title":"Основи Java","instructor":"Олена Коваль"}
```

## Додати відгук до курсу з id 1

```http
POST http://localhost:8080/api/courses/1/reviews
Content-Type: application/json

{"author":"Іван","text":"Пояснення зрозумілі, багато практики.","rating":5}
```

## Отримати відгуки (найновіші першими)

```http
GET http://localhost:8080/api/courses/1/reviews
```

## Неіснуючий курс повертає 404

```http
POST http://localhost:8080/api/courses/999999/reviews
Content-Type: application/json

{"author":"Іван","text":"Тест","rating":4}
```

## Порожній текст повертає 400

```http
POST http://localhost:8080/api/courses/1/reviews
Content-Type: application/json

{"author":"Іван","text":"  ","rating":4}
```

## Видалити відгук

```http
DELETE http://localhost:8080/api/reviews/{reviewId}
```
