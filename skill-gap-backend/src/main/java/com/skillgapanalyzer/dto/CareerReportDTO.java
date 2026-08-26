package com.skillgapanalyzer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CareerReportDTO {
    private Long analysisId;
    private String username;
    private String fullName;
    private String targetJobRole;
    private String industry;
    private String level;
    private Double matchPercentage;
    private Integer careerReadinessScore;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private List<SkillGapResponse.CourseRecommendation> suggestedCourses;
    private List<String> projectRecommendations;
    private String learningRoadmap;
    private String aiInsights;
    private LocalDateTime generatedAt;
}
