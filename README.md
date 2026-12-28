# IndieHeaven — платформа за indie игри и състезания


  
## 1. Общо описание и концепция
  
**IndieHeaven** е платформа, вдъхновена от itch.io и Steam. Разработчиците публикуват игри, изграждат портфолио, работят в отбори и участват в game jam-ове, турнири и предизвикателства, чиито правила се задават от организатора.
  
### Текущо състояние
| Модул | Статус |
|---|---|
| Проект и схема на базата данни | ✅ Готово |
| Регистрация и вход | ✅ Готово |
| Отбори | ✅ Готово |
| Игри | ✅ Готово |
| Версии на игри | 🔧 Имплементирано, не е тествано |
| Състезания: създаване, статуси, записване | ✅ Готово |
| Предаване, гласуване, класиране (опростено) | ✅ Готово |
| Жури, тежести на гласове, турнирна схема | ⏳ Планирано |
| Ревюта, любими игри, профили на разработчици | ⏳ Планирано |
| Frontend, Docker, Kubernetes, CI/CD | ⏳ Планирано |
  
---
  
## 2. Функционални изисквания
  
### 2.1. Потребители и профили
- Регистрация и вход; паролите се пазят само като BCrypt хеш.
- Профил на разработчик с портфолио от публикувани игри.
  
### 2.2. Игри
- Публикуване на игра (самостоятелно или от отбор), версии с changelog.
- Ревюта с оценка от 1 до 5 (по едно на потребител) и любими игри.
  
### 2.3. Отбори
- Създаване на отбор и добавяне на членове с роли.
  
### 2.4. Състезания
- Тип: `GAME_JAM`, `TOURNAMENT`, `CHALLENGE`.
- Участие: индивидуално или отборно, с ограничение на броя.
- Предаване: игра, резултат или линк.
- Оценяване: жури, гласуване или смесено, с тежести и критерии.
- Класиране: точки, средна оценка или турнирна схема.
  
---
  
## 3. Технологичен стек
| Слой | Технологии | Роля |
|---|---|---|
| Backend | Java 21, Spring Boot 4, Maven | REST API и бизнес логика |
| Данни | PostgreSQL, Spring Data JPA, Flyway | Съхранение и миграции |
| Сигурност | Spring Security, BCrypt | Автентикация |
| Frontend (планиран) | Next.js, Tailwind CSS | Уеб интерфейс |
| Доставка (планирана) | Docker, Kubernetes, GitHub Actions, GHCR | Разгръщане и CI/CD |
  
---
  
## 4. Системна архитектура
Пакетите са разделени по функционалност (`user`, `team`, `game`, `competition` и т.н.). Заявката минава в една посока: Controller → Service → Repository → база данни.
  
```mermaid
flowchart LR
  Client["Клиент"] -->|HTTP / JSON| C["Controller"]
  C --> S["Service (бизнес правила)"]
  S --> R["Repository"]
  R -->|JPA| DB[("PostgreSQL")]
```
  
---
  
## 5. Use Case диаграма
```mermaid
flowchart LR
  P(("Играч"))
  D(("Разработчик"))
  O(("Организатор"))
  J(("Жури"))
  P --> U1(["Разглеждане, ревюта, любими"])
  D --> U2(["Публикуване на игри и версии"])
  D --> U3(["Участие в състезания"])
  D --> U4(["Управление на отбор"])
  O --> U5(["Създаване на състезание"])
  J --> U6(["Оценяване"])
```
  
---
  
## 6. Принципи и шаблони
| Принцип / шаблон | Защо |
|---|---|
| Single Responsibility | Всеки клас има една задача |
| Repository | Достъпът до данни е отделен от логиката |
| Constructor Injection | Зависимостите са видими и лесни за подмяна в тестове |
| DTO (Java records) | Заявките не записват директно в базата |
  
---
  
## 7. Релационна база данни
```mermaid
erDiagram
  USERS {
    BIGSERIAL id PK
    VARCHAR username
    VARCHAR email
    VARCHAR password_hash
    TIMESTAMP created_at
  }
  DEVELOPER_PROFILES {
    BIGSERIAL id PK
    BIGINT user_id FK
    VARCHAR display_name
    TEXT bio
  }
  TEAMS {
    BIGSERIAL id PK
    VARCHAR name
    TEXT description
    BIGINT created_by FK
  }
  TEAM_MEMBERS {
    BIGINT team_id PK,FK
    BIGINT user_id PK,FK
    VARCHAR role
  }
  GAMES {
    BIGSERIAL id PK
    BIGINT owner_id FK
    BIGINT team_id FK
    VARCHAR title
    TEXT description
    NUMERIC price
    TIMESTAMP created_at
  }
  GAME_BUILDS {
    BIGSERIAL id PK
    BIGINT game_id FK
    VARCHAR version
    TEXT file_url
    TEXT changelog
    TIMESTAMP uploaded_at
  }
  REVIEWS {
    BIGSERIAL id PK
    BIGINT game_id FK
    BIGINT user_id FK
    SMALLINT rating
    TEXT body
  }
  GAME_FAVORITES {
    BIGINT user_id PK,FK
    BIGINT game_id PK,FK
  }
  COMPETITIONS {
    BIGSERIAL id PK
    BIGINT organizer_id FK
    VARCHAR name
    TEXT description
    TEXT rules
    VARCHAR type
    VARCHAR participant_mode
    VARCHAR submission_type
    VARCHAR evaluation_type
    VARCHAR ranking_type
    TIMESTAMP start_date
    TIMESTAMP end_date
    VARCHAR status
    INTEGER max_participants
  }
  COMPETITION_PARTICIPANTS {
    BIGSERIAL id PK
    BIGINT competition_id FK
    BIGINT user_id FK
    BIGINT team_id FK
  }
  COMPETITION_JURY {
    BIGINT competition_id PK,FK
    BIGINT user_id PK,FK
  }
  VOTER_WEIGHTS {
    BIGINT competition_id PK,FK
    VARCHAR voter_group PK
    NUMERIC weight
  }
  SUBMISSIONS {
    BIGSERIAL id PK
    BIGINT competition_id
    BIGINT participant_id FK
    BIGINT game_id FK
    NUMERIC score
    TEXT link
    TIMESTAMP submitted_at
  }
  EVALUATION_CRITERIA {
    BIGSERIAL id PK
    BIGINT competition_id FK
    VARCHAR name
    INTEGER max_score
  }
  EVALUATIONS {
    BIGSERIAL id PK
    BIGINT competition_id
    BIGINT submission_id FK
    BIGINT criterion_id FK
    BIGINT evaluator_id FK
    NUMERIC score
  }
  TOURNAMENT_MATCHES {
    BIGSERIAL id PK
    BIGINT competition_id FK
    INTEGER round
    INTEGER match_number
    BIGINT participant1_id FK
    BIGINT participant2_id FK
    BIGINT winner_id FK
  }
  USERS ||--o| DEVELOPER_PROFILES : "user_id"
  USERS ||--o{ TEAMS : "created_by"
  TEAMS ||--o{ TEAM_MEMBERS : "team_id"
  USERS ||--o{ TEAM_MEMBERS : "user_id"
  USERS ||--o{ GAMES : "owner_id"
  TEAMS |o--o{ GAMES : "team_id"
  GAMES ||--o{ GAME_BUILDS : "game_id"
  GAMES ||--o{ REVIEWS : "game_id"
  USERS ||--o{ REVIEWS : "user_id"
  USERS ||--o{ GAME_FAVORITES : "user_id"
  GAMES ||--o{ GAME_FAVORITES : "game_id"
  USERS ||--o{ COMPETITIONS : "organizer_id"
  COMPETITIONS ||--o{ COMPETITION_PARTICIPANTS : "competition_id"
  USERS |o--o{ COMPETITION_PARTICIPANTS : "user_id"
  TEAMS |o--o{ COMPETITION_PARTICIPANTS : "team_id"
  COMPETITIONS ||--o{ COMPETITION_JURY : "competition_id"
  USERS ||--o{ COMPETITION_JURY : "user_id"
  COMPETITIONS ||--o{ VOTER_WEIGHTS : "competition_id"
  GAMES |o--o{ SUBMISSIONS : "game_id"
  COMPETITION_PARTICIPANTS ||--o{ SUBMISSIONS : "participant_id"
  COMPETITIONS ||--o{ EVALUATION_CRITERIA : "competition_id"
  USERS ||--o{ EVALUATIONS : "evaluator_id"
  SUBMISSIONS ||--o{ EVALUATIONS : "submission_id"
  EVALUATION_CRITERIA ||--o{ EVALUATIONS : "criterion_id"
  COMPETITIONS ||--o{ TOURNAMENT_MATCHES : "competition_id"
  COMPETITION_PARTICIPANTS |o--o{ TOURNAMENT_MATCHES : "participant1_id"
  COMPETITION_PARTICIPANTS |o--o{ TOURNAMENT_MATCHES : "participant2_id"
  COMPETITION_PARTICIPANTS |o--o{ TOURNAMENT_MATCHES : "winner_id"
```
  
---
  
## 8. Динамичен модел
  
### 8.1. Регистрация
```mermaid
sequenceDiagram
  actor U as Потребител
  participant C as AuthController
  participant R as UserRepository
  participant DB as PostgreSQL
  U->>C: POST /api/auth/register
  C->>R: existsByUsernameOrEmail()
  R->>DB: SELECT
  C->>C: BCrypt хеш на паролата
  C->>R: save(user)
  R->>DB: INSERT
  C-->>U: 201 Created
```
  
### 8.2. Състояния на състезание
```mermaid
stateDiagram-v2
  direction LR
  [*] --> DRAFT
  DRAFT --> OPEN : отваряне за записване
  OPEN --> ACTIVE : старт
  ACTIVE --> FINISHED : край
  FINISHED --> [*]
```
  
---
  
## 9. REST API
| Метод | Endpoint | Описание | Статус |
|---|---|---|---|
| POST | `/api/auth/register` | Регистрация | ✅ |
| POST | `/api/teams` | Нов отбор | ✅ |
| POST | `/api/teams/{id}/members` | Добавяне на член (само създателят) | 🔧 |
| GET | `/api/teams/{id}/members` | Членове на отбора | 🔧 |
| GET / POST | `/api/games` | Търсене и публикуване на игри | ✅ |
| GET / POST | `/api/games/{id}/builds` | Версии на игра | 🔧 |
| GET / POST | `/api/competitions` | Списък и създаване | ✅ |
| PATCH | `/api/competitions/{id}/next-status` | DRAFT → OPEN → ACTIVE → FINISHED | ✅ |
| POST | `/api/competitions/{id}/join` | Записване (`?teamId=` за отбор) | ✅ |
| POST | `/api/competitions/{id}/criteria` | Критерий за оценяване | ✅ |
| POST | `/api/competitions/{id}/submissions` | Предаване | ✅ |
| PUT | `/api/competitions/{id}/evaluations` | Гласуване | ✅ |
| GET | `/api/competitions/{id}/leaderboard` | Класиране | ✅ |
  
В текущата версия организаторът е жури, участниците гласуват, а класирането е средна аритметична оценка (без тежести).
  
Всички заявки освен регистрацията изискват HTTP Basic вход.
  
---
  
## 10. Тестване, решения и стартиране
  
### 10.1. Тестване
Ръчно тестван с PowerShell сценарий: регистрация на двама потребители, състезание, записване, предаване, гласуване и класиране. Планирани са unit тестове (JUnit 5).
  
### 10.2. Ключови решения
| Решение | Избрано | Отхвърлено |
|---|---|---|
| Схема на базата | Flyway миграции | Автоматично генериране от Hibernate |
| Състезания | Една таблица `competitions` с настройки | Отделна таблица за всеки тип |
| Участник | Потребител или отбор (`CHECK`) | Две отделни таблици за участие |
  
### 10.3. Стартиране
Нужни са JDK 21 и PostgreSQL с база, потребител и парола `indieheaven` (само за локална разработка).
  
```powershell
.\mvnw.cmd spring-boot:run
```
