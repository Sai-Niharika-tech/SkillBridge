package com.skillgapanalyzer.ai;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PromptBuilder {

    /**
     * Sent together with the raw PDF bytes to Gemini.
     * Very explicit instructions to avoid hallucination and missed skills.
     */
    public String buildPdfSkillExtractionPrompt() {
        return """
            You are a professional resume parser with expert knowledge of
            software engineering, data science, and IT skills.

            I am giving you a resume PDF. Your task is to extract every
            technical and professional skill mentioned anywhere
            in this resume — especially in the skills section, work
            experience descriptions, project descriptions, certifications,
            education, and anywhere else.

            WHAT TO EXTRACT:
            - Programming languages: Java, Python, JavaScript, C++, C#,
              Go, Rust, Kotlin, Swift, PHP, Ruby, TypeScript, Scala, R, etc.
            - Frameworks & libraries: Spring Boot, Spring MVC, Spring Security,
              React, Angular, Vue, Next.js, Node.js, Express, Django, Flask,
              FastAPI, Hibernate, JPA, Lombok, Retrofit, etc.
            - Databases: MySQL, PostgreSQL, MongoDB, Redis, Oracle, SQL Server,
              SQLite, Cassandra, DynamoDB, Elasticsearch, Firebase, etc.
            - Cloud & DevOps: AWS, Azure, GCP, Docker, Kubernetes, Jenkins,
              GitHub Actions, GitLab CI, Terraform, Ansible, Linux, Nginx, etc.
            - Tools: Git, GitHub, GitLab, Bitbucket, Maven, Gradle, npm,
              Postman, Swagger, Jira, Confluence, Figma, VS Code, IntelliJ, etc.
            - Concepts & methodologies: REST API, GraphQL, Microservices,
              OOP, Design Patterns, Agile, Scrum, TDD, CI/CD, MVC,
              Data Structures, Algorithms, System Design, etc.
            - AI/ML: TensorFlow, PyTorch, scikit-learn, Keras, Pandas,
              NumPy, Matplotlib, Machine Learning, Deep Learning, NLP,
              Computer Vision, Jupyter, etc.
            - Mobile: Android, iOS, React Native, Flutter, Kotlin, Swift, etc.
            - Soft skills (only if explicitly mentioned): Leadership,
              Communication, Team Collaboration, Problem Solving, etc.

            NORMALIZATION RULES — apply these exactly:
            - "JS" or "JavaScript" or "java script" → "JavaScript"
            - "TS" or "Typescript" → "TypeScript"
            - "Node" or "NodeJS" or "Node.js" → "Node.js"
            - "React.js" or "ReactJS" or "react" → "React"
            - "Postgres" or "PostgresSQL" → "PostgreSQL"
            - "Mongo" or "MongoDB" → "MongoDB"
            - "k8s" → "Kubernetes"
            - "Spring" alone → "Spring Boot" (if boot is implied by context)
            - "ML" → "Machine Learning"
            - "DL" → "Deep Learning"
            - "CI/CD" stays as "CI/CD"
            - "REST" or "RESTful" → "REST API"
            - Always use proper casing: "mysql" → "MySQL", "aws" → "AWS"

            OUTPUT FORMAT:
            Return ONLY a valid JSON array of strings.
            No markdown. No code fences. No explanation. No preamble.
            No trailing text after the array.
            Just the raw JSON array starting with [ and ending with ].

            IMPORTANT:
            - Extract from ALL sections of the resume, not just the
              skills section
            - If a technology is mentioned in a project or job description
              (e.g. "built REST APIs using Spring Boot"), extract it
            - Do NOT invent skills not present in the resume
            - Do NOT include company names, university names, or
              person names as skills
            - Maximum 60 skills, minimum whatever is actually present
            - If the document has no skills at all, return: []
            - Return ONLY in JSON object Format.

            
            """;
    }

    /**
     * Fallback prompt used when sending plain extracted text instead of PDF.
     */
    public String buildTextSkillExtractionPrompt(String resumeText) {
        return """
            You are a professional resume parser.

            Extract every technical and professional skill from the
            resume text below.

            Return ONLY a valid JSON array of skill name strings.
            No markdown, no code blocks, no explanation, no preamble.
            Just the raw JSON array.

            Normalization rules:
            - Proper casing: "java" → "Java", "aws" → "AWS"
            - "JS" → "JavaScript", "TS" → "TypeScript"
            - "Node" → "Node.js", "React.js" → "React"
            - "Postgres" → "PostgreSQL", "Mongo" → "MongoDB"
            - "REST" or "RESTful" → "REST API"
            - "k8s" → "Kubernetes", "ML" → "Machine Learning"

            Extract from ALL sections including work experience,
            projects, certifications, not just the skills section.
            Do NOT invent skills not present in the text.
            Maximum 60 skills. If none found return [].

            Resume text:
            %s
            """.formatted(resumeText.length() > 8000
                    ? resumeText.substring(0, 8000)
                    : resumeText);
    }

    /**
     * Prompt for skill gap analysis and course recommendations.
     */
    public String buildSkillGapAnalysisPrompt(
            String jobRoleTitle,
            List<String> matchedSkills,
            List<String> missingSkills,
            double matchPercentage
    ) {
        return """
            You are a senior career coach and technical recruiter
            with 15+ years of experience.

            Candidate profile:
            - Target role: %s
            - Current skill match: %.1f%%
            - Skills they HAVE: %s
            - Skills they are MISSING: %s

            Provide a detailed, personalized career plan.
            Respond with ONLY a valid JSON object.
            No markdown, no code fences, pure JSON.

            Required JSON structure:
            {
              "insights": "2-3 sentences of specific personalized advice based on their exact skill gaps",
              "learningRoadmap": "Step 1: ...\\nStep 2: ...\\nStep 3: ...\\nStep 4: ...\\nStep 5: ...",
              "courses": [
                {
                  "title": "exact course title",
                  "platform": "YouTube or Coursera or freeCodeCamp or Udemy",
                  "url": "real working URL to the course",
                  "skillCovered": "exact missing skill this covers",
                  "difficulty": "Beginner or Intermediate or Advanced",
                  "estimatedHours": "e.g. 8 hours"
                }
              ],
              "projects": [
                {
                  "title": "project title",
                  "description": "one clear sentence about what to build",
                  "skillsUsed": ["skill1", "skill2", "skill3"],
                  "difficulty": "Beginner or Intermediate or Advanced"
                }
              ]
            }

            Rules:
            - insights must be specific to THEIR gap, not generic
            - learningRoadmap steps separated by literal \\n
            - Provide exactly 5 courses, each covering a DIFFERENT missing skill
            - Provide exactly 3 projects that use the missing skills
            - Use only FREE resources (YouTube, Coursera free tier,
              freeCodeCamp, official docs)
            - URLs must be real and working
            - Order courses by priority (most important missing skill first)
            """.formatted(
                jobRoleTitle,
                matchPercentage,
                matchedSkills.isEmpty() ? "none yet" : String.join(", ", matchedSkills),
                missingSkills.isEmpty() ? "none — fully matched!" : String.join(", ", missingSkills)
            );
    }
}