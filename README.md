# Occasio Backend

Backend service for the **Occasio** event platform, built with **Spring Boot 3.3.5** and **Java 25 (LTS)**. It provides REST APIs for identity and authentication, event publishing and admin approval, organizer credit management, ticket booking, QR ticket/work-pass scanning, work-pay applications, attendance tracking, worker payments, disputes, and email notifications.

> **API Base URL:** `http://localhost:8080/api`  
> **Health Check:** `http://localhost:8080/api/actuator/health`  
> **Swagger UI:** `http://localhost:8080/api/swagger-ui.html`  
> **OpenAPI Spec:** `http://localhost:8080/api/v3/api-docs`

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language & Framework | Java 25 (LTS), Spring Boot 3.3.5 (`web`, `validation`, `security`, `data-jpa`, `mail`, `actuator`) |
| Database & Migrations | MySQL 8.0 (`mysql-connector-j`), Flyway (`flyway-core`, `flyway-mysql`) |
| Authentication & Security | Spring Security (stateless), JWT (`jjwt` 0.12.6, HS256, HttpOnly cookie), BCrypt |
| Payments | Razorpay Java SDK (`1.4.6`) with HMAC-SHA256 checkout & webhook signature verification |
| QR Codes | Google ZXing (`3.5.3`) |
| API Documentation | Springdoc OpenAPI (`2.6.0`) |
| Testing | Spring Boot Test, Spring Security Test, H2 (in-memory, MySQL compatibility mode) |
| Build & Local Infra | Maven, Docker Compose |

---

## Project Structure

```text
Occasio-backend/
├── docker-compose.yml              # Local MySQL 8.0 container
├── pom.xml                         # Maven configuration and dependencies
├── .env.example                    # Template for required environment variables
└── src/
    ├── main/
    │   ├── java/com/occasio/
    │   │   ├── OccasioApplication.java
    │   │   ├── config/             # Security, CORS, OpenAPI, Razorpay, Async, Scheduling
    │   │   ├── controller/         # REST controllers (16 active + 1 placeholder AdminController)
    │   │   ├── dto/                # Request/response records grouped by domain
    │   │   ├── entity/             # 21 JPA entity classes
    │   │   ├── enums/              # Domain and error enums
    │   │   ├── exception/          # Business/not-found exceptions & global handler
    │   │   ├── notification/       # Email sender & notification dispatcher
    │   │   ├── payment/            # Razorpay gateway & signature verifier
    │   │   ├── qr/                 # Opaque token generator & QR code service
    │   │   ├── repository/         # 20 Spring Data JPA repositories
    │   │   ├── scheduler/          # Background jobs (expiry, attendance, reconciliation, retries)
    │   │   ├── security/           # JWT filter/service, rate limiting, token hashing
    │   │   ├── service/            # Domain service layer (under active development)
    │   │   └── util/               # Money value object (integer paise)
    │   └── resources/
    │       ├── application.properties       # Shared base config (env-variable driven)
    │       ├── application-prod.properties  # Production overrides
    │       └── db/migration/                # Flyway SQL migrations (V1__identity.sql)
    └── test/
        ├── java/com/occasio/ApiSmokeTest.java
        └── resources/application-test.properties
```

---

## Prerequisites

- **Java 25 (LTS)**
- **Maven 3.9+**
- **MySQL 8.0** (or **Docker** with Docker Compose)

---

## Local Setup

### 1. Configure Environment Variables

Copy `.env.example` to `.env` and fill in your local values:

```bash
cp .env.example .env
```

Never commit `.env` or any file containing real credentials. Both `.env` and `application-local.properties` are excluded via `.gitignore`.

| Variable | Description | Default in `application.properties` |
|---|---|---|
| `SPRING_PROFILES_ACTIVE` | Active Spring profile (`local`, `prod`, `test`) | `local` |
| `PORT` | Server port | `8080` |
| `DB_URL` | MySQL JDBC URL | `jdbc:mysql://localhost:3306/occasio?useSSL=false&serverTimezone=UTC` |
| `DB_USERNAME` | MySQL username | `occasio` |
| `DB_PASSWORD` | MySQL password (required for MySQL / Docker Compose) | *(empty)* |
| `MYSQL_ROOT_PASSWORD` | Root password used by `docker-compose.yml` | *(none — required by Compose)* |
| `JWT_SECRET` | HS256 signing secret (min. 32 bytes / 256 bits) | *(required unless using `local` profile)* |
| `RAZORPAY_KEY_ID` | Razorpay public key ID (optional for local runs) | *(empty)* |
| `RAZORPAY_KEY_SECRET` | Razorpay key secret (optional for local runs) | *(empty)* |
| `RAZORPAY_WEBHOOK_SECRET` | Razorpay webhook HMAC secret | *(empty)* |
| `MAIL_HOST` | SMTP host | `localhost` |
| `MAIL_PORT` | SMTP port | `1025` |
| `MAIL_USERNAME` | SMTP username | *(empty)* |
| `MAIL_PASSWORD` | SMTP password | *(empty)* |
| `MAIL_FROM` | Sender address for outbound email | `no-reply@localhost` |
| `COOKIE_SECURE` | Set `true` in production (HTTPS only) | `false` |

> **Alternative (local file):** Developers may create an ignored `src/main/resources/application-local.properties` to override local datasource URL, credentials, or Hibernate settings (`ddl-auto=update`) when running the `local` profile. Keep real credentials strictly in `.env` or `application-local.properties`—never in `application.properties`.

### 2. Start MySQL

Using Docker Compose (reads `MYSQL_ROOT_PASSWORD` and `DB_PASSWORD` from `.env`):

```bash
docker compose up -d
```

Or point `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` to an existing local MySQL 8 instance.

### 3. Run the Application

Load your `.env` values into your shell environment and start Spring Boot:

```bash
mvn spring-boot:run
```

On Windows PowerShell, you can load `.env` variables before running:

```powershell
Get-Content .env | Where-Object { $_ -and -not $_.StartsWith('#') } | ForEach-Object {
    $name, $value = $_ -split '=', 2
    [System.Environment]::SetEnvironmentVariable($name.Trim(), $value.Trim(), 'Process')
}
mvn spring-boot:run
```

---

## Build & Testing

Tests run with the `test` profile against an in-memory **H2** database (MySQL compatibility mode, Flyway disabled), so no running MySQL server is required.

```bash
# Run unit and smoke tests
mvn test

# Package the application JAR
mvn clean package
```

---

## API Overview

All routes are served under the `/api` context path.

| Domain | Base / Key Routes | Access |
|---|---|---|
| Auth | `POST /auth/register`, `/verify-otp`, `/resend-otp`, `/login`, `/admin/login`, `/logout`, `/forgot-password`, `/reset-password`, `GET /auth/me` | Public (except `/logout`, `/me`) |
| Public Events | `GET /events`, `GET /events/{eventId}` | Public |
| Profile | `GET/PATCH /me`, `GET/PATCH /organizer/profile` | Authenticated / `ORGANIZER` |
| Notifications | `GET /notifications`, `PATCH /notifications/{notificationId}/read` | Authenticated |
| Organizer Events | `POST/GET /organizer/events`, `GET/PATCH /organizer/events/{eventId}`, `POST .../submit`, `POST .../cancel` | `ORGANIZER` |
| Organizer Credits | `GET /organizer/credits`, `POST /organizer/credits/purchases` | `ORGANIZER` |
| Bookings | `POST/GET /participant/bookings`, `GET /participant/bookings/{bookingId}`, `POST .../cancel` | `PARTICIPANT` |
| Payments & Webhooks | `POST /payments/razorpay/order`, `POST /payments/razorpay/verify`, `POST /webhooks/razorpay` | `PARTICIPANT` / `ORGANIZER` (webhook verified via HMAC) |
| Work Applications | `POST /participant/events/{eventId}/applications`, `GET /participant/applications`, `POST .../withdraw`, `GET /organizer/events/{eventId}/applications`, `POST .../accept`, `POST .../reject` | `PARTICIPANT` / `ORGANIZER` |
| Scanning & Attendance | `POST /organizer/scan/ticket`, `POST /organizer/scan/work-pass`, `GET /organizer/scan/log`, `GET /participant/attendance`, `GET /organizer/events/{eventId}/attendance`, `POST /organizer/applications/{applicationId}/attendance/manual` | `ORGANIZER` / `PARTICIPANT` |
| Worker Payments & Disputes | `POST /organizer/applications/{applicationId}/worker-payments`, `GET /organizer/payments`, `GET /participant/payments`, `POST /participant/payments/{paymentId}/disputes`, `GET /participant/complaints`, `GET /admin/complaints`, `POST /admin/complaints/{complaintId}/resolve` | `ORGANIZER` / `PARTICIPANT` / `ADMIN` |
| Admin | `GET /admin/events/pending`, `POST /admin/events/{eventId}/approve`, `POST .../reject`, `GET /admin/bookings`, `/applications`, `/payments`, `/credits`, `GET /admin/organizers`, `GET /admin/organizers/{organizerId}`, `POST .../review` | `ADMIN` |

---

## Scheduled Jobs

The following jobs are disabled by default and enabled via properties:

- `occasio.jobs.attendance-window-enabled=true` (`occasio.jobs.attendance-window-ms`, default `300000`)
- `occasio.jobs.reconciliation-enabled=true` (`occasio.jobs.reconciliation-ms`, default `600000`)
- `occasio.jobs.reservation-expiry-enabled=true` (`occasio.jobs.reservation-expiry-ms`, default `60000`)

`NotificationRetryJob` runs on `occasio.jobs.notification-retry-ms` (default `120000`).

---

## Security & Development Notes

- **Secrets management:** All credentials (`DB_PASSWORD`, `JWT_SECRET`, `RAZORPAY_*`, `MAIL_PASSWORD`) are injected from environment variables or ignored local config files.
- **Production checklist:** Set `SPRING_PROFILES_ACTIVE=prod`, `COOKIE_SECURE=true`, a strong `JWT_SECRET`, explicit `occasio.cors.allowed-origins`, and complete Flyway migrations for all tables before running with `ddl-auto=validate`.
- **Current status:** This repository contains the backend architecture, configuration, entities, repositories, DTOs, security layer, payment/QR/mail adapters, and controller contracts. Service-layer business logic and additional Flyway migrations (beyond `V1__identity.sql`) are under active development; see `OCCASIO_INITIAL_AUDIT.md` (if present locally) for details.
