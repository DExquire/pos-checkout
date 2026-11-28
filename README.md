# POS Checkout

Касса точки продаж: каталог товаров, корзина, оформление чека с выбором способа оплаты, история продаж и выручка.

**Стек:** Vue 3 · TypeScript · Pinia · Vite (frontend) + Java 17 · Spring Boot 3.3 · Spring Data JPA · REST (backend). БД: H2 (dev) либо PostgreSQL + Flyway (profile `postgres`).

**Архитектура backend:** слои controller → service → repository, DTO + валидация, глобальная обработка ошибок (единый JSON `ApiError`), документация OpenAPI (Swagger UI).

## Быстрый старт через Docker (всё одной командой)

Нужен только Docker-движок — подойдёт **OrbStack**.
```bash
cd pos-checkout
docker compose up --build
```
Поднимутся PostgreSQL + backend + frontend. Открой **http://localhost:8091**.
- Frontend (nginx): http://localhost:8091
- Backend API / Swagger: http://localhost:8082/swagger-ui.html
- Остановить: `docker compose down` (добавь `-v`, чтобы стереть данные БД).

## Запуск вручную (dev)

Нужны **JDK 17+**, **Node 18+** и **Maven** (или открой `backend` в IntelliJ IDEA). Открой два терминала.

### 1. Backend (Spring Boot, порт 8082)

**Вариант A — без БД (dev, in-memory H2):**
```bash
cd pos-checkout/backend
mvn spring-boot:run
```
По умолчанию активен профиль `dev`: H2 в памяти, каталог засеивается автоматически.
- REST API: http://localhost:8082/api/products , http://localhost:8082/api/sales
- Swagger UI: http://localhost:8082/swagger-ui.html
- H2-консоль: http://localhost:8082/h2-console

**Вариант B — PostgreSQL + Flyway (профиль `postgres`):**
```bash
cd pos-checkout
docker compose up -d db
cd backend
SPRING_PROFILES_ACTIVE=postgres mvn spring-boot:run
```
Flyway сам создаст схему и засеет каталог (`src/main/resources/db/migration`).

### 2. Frontend (Vite dev-server, порт 5174)
```bash
cd pos-checkout/frontend
npm install
npm run dev
```
Открой http://localhost:5174 — Vite проксирует `/api` на бэкенд (8082).

## Тесты
```bash
cd backend && mvn test
```
- `SaleServiceImplTest` — модульные тесты оформления чека (Mockito).
- `PostgresIntegrationTest` — интеграционный на реальном PostgreSQL через Testcontainers (Flyway + сид). Требует запущенного Docker (OrbStack).

## CI
`.github/workflows/ci-pos.yml` — на push/PR гоняет тесты бэкенда (`mvn verify`) и сборку фронтенда.

## Сборка production
```bash
cd backend  && mvn clean package     # jar в target/
cd frontend && npm run build         # статика в dist/
```
