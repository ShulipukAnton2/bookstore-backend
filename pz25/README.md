# Каталог навчального обладнання

Backend-проєкт на Spring Boot 3.4 і PostgreSQL для практичної роботи 2.5.

## Запуск

Потрібні JDK 21, Maven і Docker. Підняти базу та застосунок:

```powershell
docker compose up -d
mvn spring-boot:run
```

Liquibase сам створює таблицю, початкові записи, пошуковий вектор, GIN-індекс і тригер.

## Перевірка

```powershell
mvn test
```

Тести запускають PostgreSQL 16 у Testcontainers і перевіряють окремо підготовлені дані.
Приклади HTTP-запитів наведено у [requests.md](requests.md).
