# Global Puzzle Challenge Platform

Advanced dark-themed Java full-stack PBL starter project.

## Stack
- Java 21, Spring Boot 3.4.5, Spring Web, Spring Data JPA, Spring Security, Bean Validation
- PostgreSQL (default) or H2 for quick local development
- React 18, Vite, JavaScript, CSS
- Maven

## Features included
- Player registration and login (HTTP Basic authentication for the starter; BCrypt password hashing)
- Puzzle catalogue and difficulty/category filtering
- Game session submission and server-side score calculation
- Leaderboard
- Daily challenge retrieval and attempt submission
- Achievement awarding
- Admin endpoints for puzzle creation/deletion and dashboard statistics
- Responsive dark gaming UI

This is a runnable project foundation. Puzzle content is seeded with sample records. The Sudoku, word, number, memory and logic game views are interactive starter implementations; production-grade multiplayer, email verification, OAuth, rate limiting and tournament scheduling are future extensions.

## Quickest run (Windows, no Maven or Node needed)
Double-click **`RUN.bat`**. It starts the self-contained jar (React UI + REST API + H2 database) on port 8080:
- App: `http://localhost:8080`
- Admin login: `admin` / `Admin@123`

`START-DEMO.bat` also starts the Vite dev server on `http://localhost:5173`.

## Requirements
- JDK 21
- Maven 3.9+
- Node.js 20+
- PostgreSQL 15+ (optional if using H2 profile)

## 1. Start backend with H2 (fastest)
From `backend/`:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
Backend: `http://localhost:8080`
H2 console: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:puzzledb`, user `sa`, blank password)

The development profile uses an in-memory database and seeds sample puzzles and a daily challenge at startup.

## 2. Start backend with PostgreSQL
Create a database:
```sql
CREATE DATABASE puzzle_challenge;
```
Set environment variables (PowerShell):
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/puzzle_challenge"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="your_password"
```
Then:
```bash
mvn spring-boot:run
```

## 3. Start frontend
From `frontend/`:
```bash
npm install
npm run dev
```
Open the URL printed by Vite (normally `http://localhost:5173`).

## Demo login
A seeded admin account is created only in the dev profile:
- username: `admin`
- password: `Admin@123`

Register a player from the UI. HTTP Basic credentials are used for authenticated endpoints. Change the demo password and configure stronger production security before deployment.

## API overview
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register player |
| GET | `/api/puzzles` | Browse puzzles |
| GET | `/api/puzzles/{id}` | Puzzle details |
| POST | `/api/games/submit` | Submit an attempt and calculate score |
| GET | `/api/leaderboard` | Global leaderboard |
| GET | `/api/daily-challenges/today` | Today's challenge |
| POST | `/api/daily-challenges/{id}/attempts` | Submit daily attempt |
| GET | `/api/admin/stats` | Admin dashboard statistics |
| POST | `/api/admin/puzzles` | Create puzzle (admin) |
| DELETE | `/api/admin/puzzles/{id}` | Delete puzzle (admin) |

## Notes
- For coursework/demo use. Before public deployment, add JWT/session lifecycle, CSRF strategy appropriate to the client, stronger validation, migrations (Flyway), audit logging, monitoring, rate limits and tests.
- API security is configured with HTTP Basic to keep local setup transparent. Passwords are BCrypt-hashed.
