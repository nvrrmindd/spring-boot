# Dastarkhan API — SIS 1

REST API рецептов казахской кухни. Spring Boot 3, Java 17, хранение в памяти.

## Запуск
```bash
mvn spring-boot:run          # профиль dev, порт 8080
mvn spring-boot:run -Pprod   # профиль prod, порт 8081
mvn clean package            # собрать jar в target/
```

## Эндпоинты
| Метод  | URL                 | Успех | Ошибки   |
|--------|---------------------|-------|----------|
| GET    | /api/recipes        | 200   | —        |
| GET    | /api/recipes/{id}   | 200   | 400, 404 |
| POST   | /api/recipes        | 201   | 400      |
| PUT    | /api/recipes/{id}   | 200   | 400, 404 |
| DELETE | /api/recipes/{id}   | 204   | 400, 404 |

Все запросы — в `recipes.http`.
