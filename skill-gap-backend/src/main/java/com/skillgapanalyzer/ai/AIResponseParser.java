package com.skillgapanalyzer.ai;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.skillgapanalyzer.dto.SkillGapResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class AIResponseParser {

    private final ObjectMapper objectMapper;

    /**
     * Parses a JSON array of skill strings from Gemini response.
     * Handles markdown fences, extra whitespace, trailing commas.
     */
    public List<String> parseSkillList(String aiResponse) {
        if (aiResponse == null || aiResponse.isBlank()) {
            log.warn("parseSkillList: empty AI response");
            return Collections.emptyList();
        }

        try {
            String cleaned = cleanJson(aiResponse);
            log.debug("parseSkillList cleaned: {}", cleaned);

            // Find the JSON array boundaries
            int start = cleaned.indexOf('[');
            int end   = cleaned.lastIndexOf(']');

            if (start == -1 || end == -1 || end <= start) {
                log.warn("No JSON array found in response: {}", cleaned);
                return fallbackSplit(aiResponse);
            }

            String arrayJson = cleaned.substring(start, end + 1);
            List<String> skills = objectMapper.readValue(
                    arrayJson, new TypeReference<List<String>>() {});

            // Filter out empty or suspiciously long entries
            List<String> filtered = skills.stream()
                    .filter(s -> s != null && !s.isBlank() && s.length() < 60)
                    .map(String::trim)
                    .distinct()
                    .toList();

            log.info("Parsed {} skills from AI response", filtered.size());
            return filtered;

        } catch (Exception e) {
            log.warn("JSON parse failed for skill list: {} — trying fallback split",
                    e.getMessage());
            return fallbackSplit(aiResponse);
        }
    }

    /**
     * Parses full skill gap analysis JSON from Gemini.
     */
    public AIAnalysisResult parseAnalysisResponse(String aiResponse) {
        if (aiResponse == null || aiResponse.isBlank()) {
            log.warn("parseAnalysisResponse: empty AI response");
            return AIAnalysisResult.empty();
        }

        try {
            String cleaned = cleanJson(aiResponse);

            int start = cleaned.indexOf('{');
            int end   = cleaned.lastIndexOf('}');

            if (start == -1 || end == -1) {
                log.warn("No JSON object found in analysis response");
                return AIAnalysisResult.empty();
            }

            String jsonStr = cleaned.substring(start, end + 1);
            JsonNode root = objectMapper.readTree(jsonStr);

            String insights = text(root, "insights");
            String roadmap  = text(root, "learningRoadmap");

            List<SkillGapResponse.CourseRecommendation> courses = new ArrayList<>();
            if (root.has("courses") && root.get("courses").isArray()) {
                for (JsonNode c : root.get("courses")) {
                    courses.add(SkillGapResponse.CourseRecommendation.builder()
                            .title(text(c, "title"))
                            .platform(text(c, "platform"))
                            .url(text(c, "url"))
                            .duration(text(c, "estimatedHours"))
                            .level(text(c, "difficulty"))
                            .build());
                }
            }

            List<String> projects = new ArrayList<>();
            if (root.has("projects") && root.get("projects").isArray()) {
                for (JsonNode p : root.get("projects")) {
                    String title = text(p, "title");
                    String desc  = text(p, "description");
                    if (!title.isBlank()) {
                        projects.add(desc.isBlank() ? title : title + ": " + desc);
                    }
                }
            }

            return AIAnalysisResult.builder()
                    .insights(insights)
                    .learningRoadmap(roadmap)
                    .courses(courses)
                    .projectRecommendations(projects)
                    .build();

        } catch (Exception e) {
            log.error("Failed to parse analysis response: {}", e.getMessage());
            return AIAnalysisResult.empty();
        }
    }

    // ── Helpers ──

    private String cleanJson(String raw) {
        String s = raw.trim();
        // Strip markdown code fences
        if (s.startsWith("```json")) s = s.substring(7);
        else if (s.startsWith("```"))  s = s.substring(3);
        if (s.endsWith("```"))         s = s.substring(0, s.length() - 3);
        return s.trim();
    }

    private String text(JsonNode node, String field) {
        if (node != null && node.has(field) && !node.get(field).isNull()) {
            return node.get(field).asText("").trim();
        }
        return "";
    }

    /**
     * Last-resort: split by comma or newline to extract skill-like tokens.
     */
    private List<String> fallbackSplit(String text) {
        List<String> result = new ArrayList<>();
        String[] parts = text.split("[,\\n\"\\[\\]]");
        for (String part : parts) {
            String s = part.replaceAll("[^a-zA-Z0-9.+# /-]", "").trim();
            if (!s.isBlank() && s.length() > 1 && s.length() < 40) {
                result.add(s);
            }
        }
        log.info("Fallback split produced {} skills", result.size());
        return result;
    }

    // ── Inner result class ──
    @lombok.Data
    @lombok.Builder
    @lombok.NoArgsConstructor
    @lombok.AllArgsConstructor
    public static class AIAnalysisResult {
        private String insights;
        private String learningRoadmap;
        private List<SkillGapResponse.CourseRecommendation> courses;
        private List<String> projectRecommendations;

        public static AIAnalysisResult empty() {
            return AIAnalysisResult.builder()
                    .insights("Analysis complete. Focus on missing skills to improve your score.")
                    .learningRoadmap(
                        "1. Identify priority skills\n" +
                        "2. Take free online courses\n" +
                        "3. Build practical projects\n" +
                        "4. Update your portfolio\n" +
                        "5. Apply for roles")
                    .courses(Collections.emptyList())
                    .projectRecommendations(Collections.emptyList())
                    .build();
        }
    }
}
