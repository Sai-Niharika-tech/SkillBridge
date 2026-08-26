# SkillBridge — AI Skill-to-Job Gap Analyzer

An AI-powered full-stack web application that analyzes the gap between
a user's current skills and their target job role requirements.

## Structure
skillbridge/
├── skillbridge-backend/ # Spring Boot REST API (Java 17)
└── skillbridge-frontend/ # React + Vite frontend

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Spring Boot 3.2, Java 17 |
| Frontend | React 18, Vite |
| Database | MySQL 8 |
| AI | Google Gemini 1.5 Flash |
| Security | Spring Security + JWT |

## Quick Start

### Backend
```bash
cd skillbridge-backend
./mvnw spring-boot:run
```

### Frontend
```bash
cd skillbridge-frontend
npm install
npm run dev
```