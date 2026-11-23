# Catalog — Spring practice: Logging/Execution-time Aspect + Caching

**Task:** write a logging & execution time aspect for the service layer and add caching to one read-heavy endpoint.

Stack: Spring Boot 3.5, Java 17+, Spring Data JPA, H2 (in-memory), Spring AOP, Spring Cache.

## Запуск

1. IntelliJ → Open → папка `catalog` (Maven подтянет зависимости сам)
2. Run `CatalogApplication`
3. Открыть `requests.http` и жать ▶ по очереди, смотреть консоль

## Структура

```
kz.kbtu.catalog
├── CatalogApplication     @EnableCaching
├── DataLoader             4 товара при старте
├── model/Product          @Entity
├── repository/ProductRepository   JpaRepository
├── service/ProductService         бизнес-логика + @Cacheable / @CacheEvict
├── aspect/LoggingAspect           @Aspect, @Around на весь service-слой
└── controller/ProductController   REST /api/products
```

## Что показать на защите (requests.http)

| # | Запрос | Что видно в консоли |
|---|---|---|
| 1 | `GET /api/products/1` | `--> ProductService.getById(..)`, SQL `select`, `returned in ~20 ms` — **cache miss** |
| 2 | `GET /api/products/1` ещё раз | аспект пишет `--> ... <-- returned in 0 ms`, **SQL нет** — **cache hit** |
| 3 | `PUT /api/products/1` | `@CacheEvict` удалил запись из кэша |
| 4 | `GET /api/products/1` | снова SQL, новые данные — кэш не отдаёт устаревшее |
| 5 | `GET /api/products` | SQL каждый раз — этот метод не кэшируется |
| 6 | `GET /api/products/999` | `xxx ... threw NoSuchElementException after N ms`, клиенту 404 |

Пример лога:
```
--> ProductService.getById(..) args=[1]
Hibernate: select p1_0.id,... from product p1_0 where p1_0.id=?
<-- ProductService.getById(..) returned in 18 ms
--> ProductService.getById(..) args=[1]
<-- ProductService.getById(..) returned in 0 ms
```

---

## Шпаргалка: AOP

**Зачем.** Логирование и замер времени — *cross-cutting concern*: нужны во всех сервисах, но к бизнес-логике не относятся. Без AOP пришлось бы копировать `long start = ...; log.info(...)` в каждый метод. Аспект пишется один раз и применяется ко всему слою.

**Термины:**
- **Aspect** — модуль сквозной логики: класс `LoggingAspect` (`@Aspect` + `@Component`)
- **Pointcut** — *где* применять: `within(kz.kbtu.catalog.service..*)` — все методы всех классов в пакете `service` и подпакетах
- **Advice** — *что* делать и *когда*: `@Around` — до и после вызова
- **Join point** — конкретный вызов метода; в коде это `ProceedingJoinPoint` (имя метода, аргументы, `proceed()`)
- **Weaving** — связывание аспекта с кодом. В Spring — в рантайме через **прокси**

**Как работает.** Spring видит, что бин `ProductService` попадает под pointcut, и подсовывает в контроллер не сам сервис, а **прокси**. Вызов: контроллер → прокси → advice → `joinPoint.proceed()` → настоящий метод → обратно в advice → контроллеру.

**Почему `@Around`, а не `@Before` / `@After`.** Только `@Around` оборачивает вызов целиком: засекаем время до `proceed()` и после. `@Before` не знает, когда метод закончился, `@After` не знает, когда он начался.

**Типы advice (могут спросить):** `@Before`, `@After` (всегда, как finally), `@AfterReturning` (успех), `@AfterThrowing` (исключение), `@Around` (всё сразу).

**Почему `throw ex` в catch.** Аспект только логирует ошибку и не должен её проглатывать, иначе контроллер не узнает об ошибке и не вернёт 404.

**Ловушка — self-invocation.** Если метод сервиса вызывает другой метод того же класса (`this.getById()`), вызов идёт мимо прокси: аспект и кэш для него не сработают.

**Ограничения Spring AOP:** работает только на Spring-бинах и только на public-методах (прокси не перехватывает private, final и static).

## Шпаргалка: кэш

**Зачем.** `GET /api/products/{id}` — read-heavy: страницу товара открывают гораздо чаще, чем товар редактируют. Кэш отдаёт результат без запроса в БД → быстрее ответ, меньше нагрузка на базу.

**Аннотации:**
- `@EnableCaching` — включает кэширование (тоже через прокси, как AOP)
- `@Cacheable(value = "products", key = "#id")` — перед вызовом ищет в кэше `products` по ключу `id`. Нашёл → возвращает сразу, **метод не выполняется**. Не нашёл → выполняет метод и кладёт результат в кэш
- `@CacheEvict(value = "products", key = "#id")` — при update/delete удаляет запись, чтобы не отдавать устаревшие данные
- (`@CachePut` — обновляет кэш новым значением, метод выполняется всегда; можно было использовать вместо evict на update)

**Ключ** `#id` — SpEL, берёт параметр метода. Без `key` Spring сам сделает ключ из всех аргументов.

**Где хранится.** Мы не подключали провайдера, поэтому Spring Boot взял `ConcurrentMapCacheManager`: обычная `ConcurrentHashMap` в памяти приложения.
Минусы: нет TTL (записи живут вечно), нет лимита размера, при нескольких инстансах у каждого свой кэш.
В проде: **Caffeine** (TTL, лимит размера, локально) или **Redis** (общий кэш для нескольких инстансов).

**Исключения не кэшируются** — `getById(999)` каждый раз идёт в БД.

**Порядок прокси — `@Order(0)` на аспекте.** На `ProductService` два прокси: логирующий и кэширующий. С `@Order(0)` логирующий снаружи, поэтому время пишется и при попадании в кэш (0 ms), и разница видна. Если поставить его внутрь, при cache hit лог вообще не появится: до метода дело не дойдёт.

**Почему кэш на сервисе, а не на контроллере.** Кэшируем бизнес-операцию «получить товар», а не HTTP-ответ. Её можно вызвать и не из контроллера, и кэш тоже сработает.
