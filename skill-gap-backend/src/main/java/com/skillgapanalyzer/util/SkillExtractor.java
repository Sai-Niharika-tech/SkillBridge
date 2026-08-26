package com.skillgapanalyzer.util;

import com.skillgapanalyzer.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class SkillExtractor {

    private final SkillRepository skillRepository;

    // Comprehensive skill keyword map: lowercase keyword → display name
    private static final Map<String, String> SKILL_MAP = new LinkedHashMap<>();

    static {
        // Programming Languages
        SKILL_MAP.put("java",           "Java");
        SKILL_MAP.put("python",         "Python");
        SKILL_MAP.put("javascript",     "JavaScript");
        SKILL_MAP.put("typescript",     "TypeScript");
        SKILL_MAP.put("kotlin",         "Kotlin");
        SKILL_MAP.put("swift",          "Swift");
        SKILL_MAP.put("scala",          "Scala");
        SKILL_MAP.put("golang",         "Go");
        SKILL_MAP.put(" go ",           "Go");
        SKILL_MAP.put("rust",           "Rust");
        SKILL_MAP.put("c++",            "C++");
        SKILL_MAP.put("c#",             "C#");
        SKILL_MAP.put("php",            "PHP");
        SKILL_MAP.put("ruby",           "Ruby");
        SKILL_MAP.put("r programming",  "R");
        SKILL_MAP.put("dart",           "Dart");
        SKILL_MAP.put("perl",           "Perl");

        // Frameworks — Backend
        SKILL_MAP.put("spring boot",    "Spring Boot");
        SKILL_MAP.put("spring mvc",     "Spring MVC");
        SKILL_MAP.put("spring security","Spring Security");
        SKILL_MAP.put("spring data",    "Spring Data");
        SKILL_MAP.put("spring cloud",   "Spring Cloud");
        SKILL_MAP.put("hibernate",      "Hibernate");
        SKILL_MAP.put("jpa",            "JPA");
        SKILL_MAP.put("django",         "Django");
        SKILL_MAP.put("flask",          "Flask");
        SKILL_MAP.put("fastapi",        "FastAPI");
        SKILL_MAP.put("express",        "Express.js");
        SKILL_MAP.put("nestjs",         "NestJS");
        SKILL_MAP.put("laravel",        "Laravel");
        SKILL_MAP.put("rails",          "Ruby on Rails");
        SKILL_MAP.put("asp.net",        "ASP.NET");
        SKILL_MAP.put("dotnet",         ".NET");

        // Frameworks — Frontend
        SKILL_MAP.put("react",          "React");
        SKILL_MAP.put("reactjs",        "React");
        SKILL_MAP.put("react.js",       "React");
        SKILL_MAP.put("angular",        "Angular");
        SKILL_MAP.put("vue",            "Vue.js");
        SKILL_MAP.put("vue.js",         "Vue.js");
        SKILL_MAP.put("next.js",        "Next.js");
        SKILL_MAP.put("nextjs",         "Next.js");
        SKILL_MAP.put("nuxt",           "Nuxt.js");
        SKILL_MAP.put("svelte",         "Svelte");
        SKILL_MAP.put("jquery",         "jQuery");
        SKILL_MAP.put("tailwind",       "Tailwind CSS");
        SKILL_MAP.put("bootstrap",      "Bootstrap");
        SKILL_MAP.put("sass",           "SASS");
        SKILL_MAP.put("scss",           "SCSS");
        SKILL_MAP.put("webpack",        "Webpack");
        SKILL_MAP.put("vite",           "Vite");
        SKILL_MAP.put("html",           "HTML");
        SKILL_MAP.put("css",            "CSS");

        // Mobile
        SKILL_MAP.put("android",        "Android");
        SKILL_MAP.put("react native",   "React Native");
        SKILL_MAP.put("flutter",        "Flutter");
        SKILL_MAP.put("ios",            "iOS");
        SKILL_MAP.put("xamarin",        "Xamarin");

        // Databases
        SKILL_MAP.put("mysql",          "MySQL");
        SKILL_MAP.put("postgresql",     "PostgreSQL");
        SKILL_MAP.put("postgres",       "PostgreSQL");
        SKILL_MAP.put("mongodb",        "MongoDB");
        SKILL_MAP.put("mongo",          "MongoDB");
        SKILL_MAP.put("redis",          "Redis");
        SKILL_MAP.put("oracle",         "Oracle DB");
        SKILL_MAP.put("sql server",     "SQL Server");
        SKILL_MAP.put("sqlite",         "SQLite");
        SKILL_MAP.put("cassandra",      "Cassandra");
        SKILL_MAP.put("dynamodb",       "DynamoDB");
        SKILL_MAP.put("elasticsearch",  "Elasticsearch");
        SKILL_MAP.put("firebase",       "Firebase");
        SKILL_MAP.put("supabase",       "Supabase");
        SKILL_MAP.put("neo4j",          "Neo4j");
        SKILL_MAP.put("mariadb",        "MariaDB");

        // Cloud & DevOps
        SKILL_MAP.put("aws",            "AWS");
        SKILL_MAP.put("amazon web services", "AWS");
        SKILL_MAP.put("azure",          "Azure");
        SKILL_MAP.put("gcp",            "GCP");
        SKILL_MAP.put("google cloud",   "GCP");
        SKILL_MAP.put("docker",         "Docker");
        SKILL_MAP.put("kubernetes",     "Kubernetes");
        SKILL_MAP.put("k8s",            "Kubernetes");
        SKILL_MAP.put("jenkins",        "Jenkins");
        SKILL_MAP.put("github actions", "GitHub Actions");
        SKILL_MAP.put("gitlab ci",      "GitLab CI");
        SKILL_MAP.put("terraform",      "Terraform");
        SKILL_MAP.put("ansible",        "Ansible");
        SKILL_MAP.put("linux",          "Linux");
        SKILL_MAP.put("ubuntu",         "Linux");
        SKILL_MAP.put("nginx",          "Nginx");
        SKILL_MAP.put("apache",         "Apache");
        SKILL_MAP.put("heroku",         "Heroku");
        SKILL_MAP.put("vercel",         "Vercel");
        SKILL_MAP.put("netlify",        "Netlify");

        // Tools
        SKILL_MAP.put("git",            "Git");
        SKILL_MAP.put("github",         "GitHub");
        SKILL_MAP.put("gitlab",         "GitLab");
        SKILL_MAP.put("bitbucket",      "Bitbucket");
        SKILL_MAP.put("maven",          "Maven");
        SKILL_MAP.put("gradle",         "Gradle");
        SKILL_MAP.put("npm",            "npm");
        SKILL_MAP.put("postman",        "Postman");
        SKILL_MAP.put("swagger",        "Swagger");
        SKILL_MAP.put("jira",           "Jira");
        SKILL_MAP.put("confluence",     "Confluence");
        SKILL_MAP.put("figma",          "Figma");
        SKILL_MAP.put("sonarqube",      "SonarQube");
        SKILL_MAP.put("intellij",       "IntelliJ IDEA");
        SKILL_MAP.put("vs code",        "VS Code");
        SKILL_MAP.put("eclipse",        "Eclipse");
        SKILL_MAP.put("jupyter",        "Jupyter");

        // Concepts & Architecture
        SKILL_MAP.put("rest api",       "REST API");
        SKILL_MAP.put("restful",        "REST API");
        SKILL_MAP.put("rest",           "REST API");
        SKILL_MAP.put("graphql",        "GraphQL");
        SKILL_MAP.put("microservices",  "Microservices");
        SKILL_MAP.put("micro services", "Microservices");
        SKILL_MAP.put("grpc",           "gRPC");
        SKILL_MAP.put("soap",           "SOAP");
        SKILL_MAP.put("kafka",          "Kafka");
        SKILL_MAP.put("rabbitmq",       "RabbitMQ");
        SKILL_MAP.put("websocket",      "WebSocket");
        SKILL_MAP.put("oauth",          "OAuth");
        SKILL_MAP.put("jwt",            "JWT");
        SKILL_MAP.put("ci/cd",          "CI/CD");
        SKILL_MAP.put("tdd",            "TDD");
        SKILL_MAP.put("agile",          "Agile");
        SKILL_MAP.put("scrum",          "Scrum");
        SKILL_MAP.put("kanban",         "Kanban");
        SKILL_MAP.put("design patterns","Design Patterns");
        SKILL_MAP.put("system design",  "System Design");
        SKILL_MAP.put("data structures","Data Structures");
        SKILL_MAP.put("algorithms",     "Algorithms");
        SKILL_MAP.put("oop",            "OOP");
        SKILL_MAP.put("solid",          "SOLID Principles");
        SKILL_MAP.put("mvc",            "MVC");
        SKILL_MAP.put("devops",         "DevOps");

        // AI/ML
        SKILL_MAP.put("machine learning","Machine Learning");
        SKILL_MAP.put("deep learning",  "Deep Learning");
        SKILL_MAP.put("tensorflow",     "TensorFlow");
        SKILL_MAP.put("pytorch",        "PyTorch");
        SKILL_MAP.put("scikit",         "scikit-learn");
        SKILL_MAP.put("keras",          "Keras");
        SKILL_MAP.put("pandas",         "Pandas");
        SKILL_MAP.put("numpy",          "NumPy");
        SKILL_MAP.put("matplotlib",     "Matplotlib");
        SKILL_MAP.put("nlp",            "NLP");
        SKILL_MAP.put("computer vision","Computer Vision");
        SKILL_MAP.put("opencv",         "OpenCV");
        SKILL_MAP.put("spark",          "Apache Spark");
        SKILL_MAP.put("hadoop",         "Hadoop");
        SKILL_MAP.put("tableau",        "Tableau");
        SKILL_MAP.put("power bi",       "Power BI");

        // Soft Skills
        SKILL_MAP.put("leadership",     "Leadership");
        SKILL_MAP.put("communication",  "Communication");
        SKILL_MAP.put("team collaboration","Team Collaboration");
        SKILL_MAP.put("problem solving","Problem Solving");
        SKILL_MAP.put("critical thinking","Critical Thinking");
        SKILL_MAP.put("time management","Time Management");
    }

    /**
     * Pattern-match skills from resume text using the SKILL_MAP.
     */
    public List<String> extractFromText(String resumeText) {
        if (resumeText == null || resumeText.isBlank()) {
            return Collections.emptyList();
        }

        String lowerText = resumeText.toLowerCase();
        Set<String> foundSkills = new LinkedHashSet<>();

        // Match against our comprehensive skill map
        for (Map.Entry<String, String> entry : SKILL_MAP.entrySet()) {
            if (lowerText.contains(entry.getKey())) {
                foundSkills.add(entry.getValue());
            }
        }

        // Also match against skills in the database
        try {
            skillRepository.findAll().forEach(skill -> {
                if (lowerText.contains(skill.getName().toLowerCase())) {
                    foundSkills.add(skill.getName());
                }
            });
        } catch (Exception e) {
            log.warn("DB skill lookup failed during pattern matching: {}",
                    e.getMessage());
        }

        List<String> result = new ArrayList<>(foundSkills);
        log.info("Pattern matching found {} skills", result.size());
        return result;
    }

    /**
     * Validates and normalizes a manually entered skill list.
     */
    public List<String> validateAndNormalize(List<String> skills) {
        if (skills == null) return Collections.emptyList();
        return skills.stream()
                .filter(s -> s != null && !s.isBlank())
                .map(String::trim)
                .map(this::normalize)
                .filter(s -> s.length() >= 2 && s.length() <= 60)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Normalizes a single skill name using the SKILL_MAP.
     */
    public String normalize(String skill) {
        if (skill == null) return "";
        String lower = skill.toLowerCase().trim();
        // Check map for known normalization
        if (SKILL_MAP.containsKey(lower)) {
            return SKILL_MAP.get(lower);
        }
        // Default: capitalize first letter of each word
        return Arrays.stream(skill.trim().split("\\s+"))
                .map(w -> w.isEmpty() ? w :
                        Character.toUpperCase(w.charAt(0)) + w.substring(1))
                .collect(Collectors.joining(" "));
    }

    // Keep old method name for compatibility
    public String normalizeSkillName(String skill) {
        return normalize(skill);
    }
}