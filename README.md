# Barber Booking System (LIA Projekt)

Detta är ett fullstack-projekt för ett frisörbokningssystem, byggt med Spring Boot 4, Java 25 och PostgreSQL.

## Teknikstack

### Backend
- **Java 25**
- **Spring Boot 4**
- **Spring Data JPA**
- **Spring Security + JWT**
- **PostgreSQL (Docker)**
- **Maven**

### Frontend
- **Vanilla HTML/CSS/JavaScript**
- **Fetch API**

## Förutsättningar
- **Docker** installerat.
- **Java 25** (för lokal körning).
- **Maven** (medföljer via `./mvnw`).

## Kom igång

### 1. Starta databasen
Använd Docker Compose för att starta PostgreSQL:
```bash
docker compose up -d
```

### 2. Starta applikationen
Kör Spring Boot via Maven:
```bash
./mvnw spring-boot:run
```

Applikationen startar på `http://localhost:8080`.


## Projektstruktur
- `entity/`: JPA Entiteter
- `repository/`: Spring Data Repositories
- `service/`: Affärslogik
- `controller/`: REST Controllers
- `dto/`: Data Transfer Objects
- `security/`: JWT och Säkerhetskonfiguration
- `exception/`: Global felhantering
- `config/`: Övrig konfiguration
