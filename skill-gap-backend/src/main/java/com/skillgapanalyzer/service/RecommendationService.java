package com.skillgapanalyzer.service;

import com.skillgapanalyzer.dto.CareerReportDTO;
import com.skillgapanalyzer.dto.SkillGapResponse;
import com.skillgapanalyzer.model.AnalysisResult;
import com.skillgapanalyzer.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
//import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RecommendationService {

    private final SkillGapService skillGapService;
    private final AuthService authService;

    /**
     * Generates a full career report DTO from a saved analysis result.
     */
    public CareerReportDTO generateReport(Long analysisId, String username) {
        User user = authService.getCurrentUser(username);
        AnalysisResult analysis = skillGapService.getAnalysisById(analysisId, user.getId());

        return CareerReportDTO.builder()
                .analysisId(analysis.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .targetJobRole(analysis.getJobRole().getTitle())
                .industry(analysis.getJobRole().getIndustry())
                .level(analysis.getJobRole().getLevel())
                .matchPercentage(analysis.getMatchPercentage())
                .careerReadinessScore(analysis.getCareerReadinessScore())
                .matchedSkills(analysis.getMatchedSkills())
                .missingSkills(analysis.getMissingSkills())
                .suggestedCourses(buildCoursesFromAnalysis(analysis))
                .projectRecommendations(buildProjectsFromAnalysis(analysis))
                .learningRoadmap(extractRoadmap(analysis.getAiRecommendations()))
                .aiInsights(extractInsights(analysis.getAiRecommendations()))
                .generatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * Returns all analyses for the current user.
     */
    public List<AnalysisResult> getUserHistory(String username) {
        User user = authService.getCurrentUser(username);
        return skillGapService.getAnalysisHistory(user.getId());
    }
    
    @Transactional
    public void deleteAnalysis(Long analysisId, String username) {
        User user = authService.getCurrentUser(username);
        // Verify the analysis belongs to this user before deleting
        skillGapService.getAnalysisById(analysisId, user.getId());
        skillGapService.deleteAnalysis(analysisId, user.getId());
        log.info("Analysis {} deleted by user {}", analysisId, username);
    }

    private List<SkillGapResponse.CourseRecommendation> buildCoursesFromAnalysis(AnalysisResult analysis) {
        // Build default course suggestions based on missing skills
        List<String> missing = analysis.getMissingSkills();
        if (missing == null || missing.isEmpty()) return List.of();

        return missing.stream()
                .limit(5)
                .map(skill -> SkillGapResponse.CourseRecommendation.builder()
                        .title("Learn " + skill + " - Complete Guide")
                        .platform("freeCodeCamp / YouTube")
                        .url("https://www.youtube.com/results?search_query=learn+" + skill.replace(" ", "+"))
                        .level("Beginner to Intermediate")
                        .duration("10-20 hours")
                        .build())
                .toList();
    }

    private List<String> buildProjectsFromAnalysis(AnalysisResult analysis) {
        List<String> missing = analysis.getMissingSkills();
        if (missing == null || missing.isEmpty()) return List.of();

        String role = analysis.getJobRole().getTitle();
        return List.of(
                "Build a CRUD app using " + (missing.size() > 0 ? missing.get(0) : "the required stack"),
                "Create a portfolio project demonstrating " + role + " skills",
                "Contribute to an open-source project related to " + role
        );
    }

    private String extractInsights(String aiRecommendations) {
        if (aiRecommendations == null) return "";
        String[] parts = aiRecommendations.split("\n\n", 2);
        return parts.length > 0 ? parts[0] : aiRecommendations;
    }

    private String extractRoadmap(String aiRecommendations) {
        if (aiRecommendations == null) return "";
        String[] parts = aiRecommendations.split("\n\n", 2);
        return parts.length > 1 ? parts[1] : "";
    }
}
