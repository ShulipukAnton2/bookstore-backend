# Приклади запитів до Recipe API

Запустіть застосунок командою `mvn spring-boot:run`. Сервер працює на `http://localhost:8080`.

## Перелік (картки)

```bash
curl http://localhost:8080/api/recipes
```

## Фільтр за кухнею

```bash
curl "http://localhost:8080/api/recipes?cuisine=Українська"
```

## Один рецепт (деталі)

```bash
curl -i http://localhost:8080/api/recipes/1
```

Неіснуючий id повертає `404`:

```bash
curl -i http://localhost:8080/api/recipes/999
```

## Створити (очікується `201`)

```bash
curl -i -X POST http://localhost:8080/api/recipes \
  -H "Content-Type: application/json" \
  -d '{"name":"Сирники","cuisine":"Українська","minutes":30,"difficulty":"Легка","imageUrl":"https://example.com/syrnyky.jpg","servings":3,"instructions":"Змішати сир, яйця та борошно; обсмажити."}'
```

## Оновити рецепт (очікується `200`; відсутній id — `404`)

```bash
curl -i -X PUT http://localhost:8080/api/recipes/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Борщ із квасолею","cuisine":"Українська","minutes":100,"difficulty":"Середня","imageUrl":"","servings":6,"instructions":"Зварити бульйон, додати квасолю, овочі та буряк."}'
```

## Видалити (очікується `204`; відсутній id — `404`)

```bash
curl -i -X DELETE http://localhost:8080/api/recipes/2
```

## Перевірити валідацію (очікується `400`)

```bash
curl -i -X POST http://localhost:8080/api/recipes \
  -H "Content-Type: application/json" \
  -d '{"name":"","cuisine":"Українська","minutes":0,"difficulty":"","servings":2,"instructions":"Кроки"}'
```
