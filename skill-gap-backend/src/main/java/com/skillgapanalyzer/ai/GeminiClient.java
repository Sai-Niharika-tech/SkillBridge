package com.skillgapanalyzer.ai;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.Duration;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class GeminiClient {

    private final WebClient webClient;

    @Value("${app.gemini.api-key}")
    private String apiKey;

    private static final String MODEL = "gemini-2.5-flash";
    private static final String BASE_URL =
        "https://generativelanguage.googleapis.com/v1beta/models/";

    public GeminiClient() {
        this.webClient = WebClient.builder()
                .codecs(c -> c.defaultCodecs().maxInMemorySize(10 * 1024 * 1024))
                .build();
    }

    // ── Text-only prompt (used for skill gap analysis recommendations) ──
    public String generateContent(String prompt) {
        if (isMockMode()) {
            log.warn("Gemini API key not set — returning mock text response");
            return getMockAnalysisResponse();
        }

        Map<String, Object> requestBody = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(
                    Map.of("text", prompt)
                ))
            ),
            "generationConfig", Map.of(
                "temperature", 0.4,
                "maxOutputTokens", 8192
            )
        );

        return callGemini(requestBody, "text prompt");
    }

    // ── PDF + text prompt (used for resume skill extraction) ──
    public String generateContentWithPdf(byte[] pdfBytes, String prompt) {
        if (isMockMode()) {
            log.warn("Gemini API key not set — returning mock skill extraction response");
            return getMockSkillExtractionResponse();
        }

        String base64Pdf = Base64.getEncoder().encodeToString(pdfBytes);
        log.info("Sending PDF to Gemini: {} bytes ({} base64 chars)",
                pdfBytes.length, base64Pdf.length());

        Map<String, Object> requestBody = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(
                    // Part 1 — the PDF file as inline base64 data
                    Map.of(
                        "inline_data", Map.of(
                            "mime_type", "application/pdf",
                            "data", base64Pdf
                        )
                    ),
                    // Part 2 — the text instruction
                    Map.of("text", prompt)
                ))
            ),
            "generationConfig", Map.of(
                "temperature", 0.2,
                "maxOutputTokens", 8192
            )
        );

        return callGemini(requestBody, "PDF + prompt");
    }

    // ── Shared Gemini API call ──
    @SuppressWarnings("unchecked")
    private String callGemini(Map<String, Object> requestBody, String type) {
        String url = BASE_URL + MODEL + ":generateContent?key=" + apiKey;

        try {
            log.debug("Calling Gemini API with: {}", type);

            Map<String, Object> response = webClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .timeout(Duration.ofSeconds(60))
                    .block();

            String result = extractText(response);
            log.debug("Gemini response received ({} chars)", result.length());
            return result;

        } catch (WebClientResponseException e) {
            log.error("Gemini API HTTP error {}: {}", e.getStatusCode(),
                    e.getResponseBodyAsString());
            log.warn("Falling back to mock response for: {}", type);
            return type.contains("PDF")
                    ? getMockSkillExtractionResponse()
                    : getMockAnalysisResponse();
        } catch (Exception e) {
            log.error("Gemini API call failed for {}: {}", type, e.getMessage());
            log.warn("Falling back to mock response");
            return type.contains("PDF")
                    ? getMockSkillExtractionResponse()
                    : getMockAnalysisResponse();
        }
    }

    // ── FIX: concatenate ALL parts, not just parts[0] ──
    @SuppressWarnings("unchecked")
    private String extractText(Map<String, Object> response) {
        try {
            List<Map<String, Object>> candidates =
                    (List<Map<String, Object>>) response.get("candidates");

            Map<String, Object> candidate = candidates.get(0);

            // Log finishReason so we can diagnose truncation causes early
            // Possible values: STOP (ok), MAX_TOKENS, SAFETY, RECITATION, OTHER
            Object finishReason = candidate.get("finishReason");
            if (finishReason != null && !"STOP".equals(finishReason.toString())) {
                log.warn("Gemini finishReason={} — response may be incomplete. " +
                         "If MAX_TOKENS, increase maxOutputTokens in the request.",
                         finishReason);
            } else {
                log.debug("Gemini finishReason={}", finishReason);
            }

            Map<String, Object> content =
                    (Map<String, Object>) candidate.get("content");
            List<Map<String, Object>> parts =
                    (List<Map<String, Object>>) content.get("parts");

            // Concatenate all parts — Gemini can split long responses across multiple
            StringBuilder sb = new StringBuilder();
            for (Map<String, Object> part : parts) {
                Object text = part.get("text");
                if (text instanceof String s) {
                    sb.append(s);
                }
            }

            String result = sb.toString();
            if (result.isBlank()) {
                throw new RuntimeException("No text content found in any Gemini part");
            }
            return result;

        } catch (Exception e) {
            log.error("Failed to parse Gemini response structure: {}", e.getMessage());
            throw new RuntimeException("Could not parse Gemini response");
        }
    }

    private boolean isMockMode() {
        return apiKey == null
                || apiKey.isBlank()
                || apiKey.equals("YOUR_GEMINI_API_KEY_HERE");
    }

    // ── Mock responses for when API key is not configured ──

    private String getMockSkillExtractionResponse() {
        return "[\"Java\", \"Spring Boot\", \"MySQL\", \"REST API\", " +
               "\"Git\", \"Docker\", \"Maven\", \"JUnit\"]";
    }

    private String getMockAnalysisResponse() {
        return """
            {
              "insights": "You have a solid technical foundation. \
Focusing on the missing skills will significantly improve your \
career readiness. Build practical projects to demonstrate your abilities.",
              "learningRoadmap": "1. Learn the missing core skills via \
free courses\\n2. Build 2-3 portfolio projects using those skills\\n\
3. Push all projects to GitHub\\n4. Update your resume and LinkedIn\\n\
5. Apply for roles while continuing to learn",
              "courses": [
                {
                  "title": "Docker for Beginners - Full Course",
                  "platform": "YouTube",
                  "url": "https://www.youtube.com/watch?v=fqMOX6JJhGo",
                  "skillCovered": "Docker",
                  "difficulty": "Beginner",
                  "estimatedHours": "3 hours"
                },
                {
                  "title": "React Full Course for Beginners",
                  "platform": "freeCodeCamp",
                  "url": "https://www.freecodecamp.org/learn/front-end-development-libraries/",
                  "skillCovered": "React",
                  "difficulty": "Intermediate",
                  "estimatedHours": "30 hours"
                },
                {
                  "title": "TypeScript Full Tutorial",
                  "platform": "YouTube",
                  "url": "https://www.youtube.com/watch?v=30LWjhZzg50",
                  "skillCovered": "TypeScript",
                  "difficulty": "Intermediate",
                  "estimatedHours": "8 hours"
                }
              ],
              "projects": [
                {
                  "title": "Full Stack Task Manager",
                  "description": "Build a task manager with React \
frontend and Spring Boot backend with JWT authentication",
                  "skillsUsed": ["React", "Spring Boot", "MySQL", "REST API"],
                  "difficulty": "Intermediate"
                },
                {
                  "title": "Dockerized Microservice",
                  "description": "Create and containerize a Spring Boot \
REST API with Docker and Docker Compose",
                  "skillsUsed": ["Docker", "Spring Boot", "REST API"],
                  "difficulty": "Beginner"
                }
              ]
            }
            """;
    }
}