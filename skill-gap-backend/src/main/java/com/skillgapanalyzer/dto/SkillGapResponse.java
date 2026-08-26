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
public class SkillGapResponse {
    private Long analysisId;
    private String jobRoleTitle;
    private Double matchPercentage;
    private Integer careerReadinessScore;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private List<String> userSkills;
    private List<CourseRecommendation> suggestedCourses;
    private List<String> projectRecommendations;
    private String learningRoadmap;
    private String aiInsights;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CourseRecommendation {
        private String title;
        private String platform;
        private String url;
        private String duration;
        private String level;
    }
}
