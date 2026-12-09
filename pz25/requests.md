# Приклади запитів

Сервер слухає `http://localhost:8080`. Базовий шлях: `/api/equipment`.

## Перша сторінка

```http
GET http://localhost:8080/api/equipment/page?page=0&size=2&sort=name,asc
```

## Друга сторінка

```http
GET http://localhost:8080/api/equipment/page?page=1&size=2&sort=name,asc
```

Відповідь містить `content`, `page`, `size`, `totalElements` і `totalPages`.

## Повнотекстовий пошук за кількома словами

```http
GET http://localhost:8080/api/equipment/search?q=навчальна%20мережа
```

Обидва слова мають бути в назві, описі або категорії; результати впорядковано за релевантністю.

## Фільтр за категорією

```http
GET http://localhost:8080/api/equipment/page?category=Інструменти&page=0&size=10&sort=price,desc
```
