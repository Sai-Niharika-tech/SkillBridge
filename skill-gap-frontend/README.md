# SkillBridge — AI Skill Gap Analyzer Frontend

React + Vite frontend for the AI Skill-to-Job Gap Analyzer.

## Tech Stack
- React 18 + Vite
- React Router v6
- Axios (API calls)
- Recharts (charts)
- React Dropzone (resume upload)
- React Hot Toast (notifications)
- Framer Motion (animations)

## Setup

### 1. Install dependencies
```bash
npm install
```

### 2. Make sure backend is running
```
http://localhost:8080
```
The Vite dev server proxies `/api` requests to the backend automatically.

### 3. Start development server
```bash
npm run dev
```

App runs at **http://localhost:5173**

## Pages

| Route | Page | Auth |
|-------|------|------|
| `/` | Home / Landing | No |
| `/register` | Register | No |
| `/login` | Login | No |
| `/dashboard` | Dashboard | Yes |
| `/analyze` | Skill Analysis | Yes |
| `/recommendations/:id` | Career Report | Yes |

## Build for Production
```bash
npm run build
```
