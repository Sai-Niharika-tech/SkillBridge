# AI Skill-to-Job Gap Analyzer — Spring Boot Backend

A REST API backend that analyzes a user's skills against job role requirements, provides AI-powered recommendations, and generates career readiness reports.

---

## Tech Stack

| Layer        | Technology                         |
|--------------|------------------------------------|
| Framework    | Spring Boot 3.2 (Java 17)          |
| Security     | Spring Security + JWT              |
| Database     | MySQL 8+ (H2 for tests)            |
| AI           | Google Gemini API (fallback: mock) |
| PDF Parsing  | Apache PDFBox 3                    |
| HTTP Client  | Spring WebFlux (WebClient)         |
| Build        | Maven                              |

---

## Project Structure

```
src/main/java/com/skillgapanalyzer/
├── config/          # Security, CORS, JWT filter, exception handler
├── controller/      # REST endpoints
├── service/         # Business logic
├── ai/              # Gemini API client, prompt builder, response parser
├── repository/      # Spring Data JPA repositories
├── model/           # JPA entities
├── dto/             # Request/response objects
└── util/            # PDF parser, skill extractor, skill matcher
```

---

## Setup & Run

### 1. Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.8+ (or use `./mvnw`)

### 2. Configure Database
Create a MySQL database:
```sql
CREATE DATABASE skillgap_db;
```

### 3. Configure application.properties
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/skillgap_db
spring.datasource.username=YOUR_MYSQL_USER
spring.datasource.password=YOUR_MYSQL_PASSWORD

app.gemini.api-key=YOUR_GEMINI_API_KEY
```

> **Note:** If you don't have a Gemini API key, the app will use mock AI responses automatically. Get a free key at https://makersuite.google.com/app/apikey

### 4. Run
```bash
./mvnw spring-boot:run
```

Server starts on **http://localhost:8080**

---

## API Endpoints

### Authentication
| Method | Endpoint             | Description          | Auth |
|--------|----------------------|----------------------|------|
| POST   | `/api/auth/register` | Register new user    | No   |
| POST   | `/api/auth/login`    | Login, receive JWT   | No   |
| GET    | `/api/auth/me`       | Get current user     | Yes  |

### Resume & Analysis
| Method | Endpoint                          | Description                          | Auth |
|--------|-----------------------------------|--------------------------------------|------|
| POST   | `/api/resume/upload`              | Upload PDF, get extracted skills     | Yes  |
| POST   | `/api/resume/upload-and-analyze`  | Upload PDF + job role → full report  | Yes  |
| POST   | `/api/resume/analyze-manual`      | Manual skill list + job role         | Yes  |
| POST   | `/api/resume/analyze`             | Extracted skills + job role          | Yes  |

### Skills
| Method | Endpoint                      | Description                   | Auth |
|--------|-------------------------------|-------------------------------|------|
| GET    | `/api/skills`                 | All skills                    | Yes  |
| GET    | `/api/skills/search?query=`   | Search skills by name         | Yes  |
| GET    | `/api/skills/categories`      | All skill categories          | No   |
| GET    | `/api/skills/grouped`         | Skills grouped by category    | Yes  |

### Job Roles
| Method | Endpoint                          | Description                    | Auth |
|--------|-----------------------------------|--------------------------------|------|
| GET    | `/api/job-roles`                  | All job roles                  | No   |
| GET    | `/api/job-roles/{id}`             | Job role with required skills  | Yes  |
| GET    | `/api/job-roles/industries`       | All industries                 | Yes  |

### Recommendations & Reports
| Method | Endpoint                               | Description                    | Auth |
|--------|----------------------------------------|--------------------------------|------|
| GET    | `/api/recommendations/report/{id}`     | Full career report             | Yes  |
| GET    | `/api/recommendations/history`         | User's analysis history        | Yes  |
| GET    | `/api/recommendations/dashboard`       | Dashboard summary              | Yes  |

---

## Example Request

### Register
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","email":"john@example.com","password":"secret123","fullName":"John Doe"}'
```

### Analyze Skills (Manual)
```bash
curl -X POST http://localhost:8080/api/resume/analyze-manual \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"manualSkills":["Java","Spring Boot","MySQL","Git"],"jobRoleId":1}'
```

### Upload Resume PDF
```bash
curl -X POST http://localhost:8080/api/resume/upload \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -F "file=@/path/to/resume.pdf"
```

---

## Running Tests
```bash
./mvnw test
```

---

## Environment Variables (alternative to properties file)

```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/skillgap_db
export SPRING_DATASOURCE_USERNAME=root
export SPRING_DATASOURCE_PASSWORD=yourpassword
export APP_GEMINI_API_KEY=your_gemini_key
```
