package com.skillgapanalyzer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationResponse {
    private List<CourseDTO> courses;
    private List<ProjectDTO> projects;
    private String roadmap;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CourseDTO {
        private String title;
        private String platform;
        private String url;
        private String skillCovered;
        private String difficulty;
        private String estimatedHours;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectDTO {
        private String title;
        private String description;
        private List<String> skillsUsed;
        private String difficulty;
        private String githubTopics;
    }
}
