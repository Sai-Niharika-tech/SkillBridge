package com.skillgapanalyzer.controller;

import com.skillgapanalyzer.dto.CareerReportDTO;
import com.skillgapanalyzer.model.AnalysisResult;
import com.skillgapanalyzer.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    /**
     * Returns the full career report for a given analysis ID.
     */
    @GetMapping("/report/{analysisId}")
    public ResponseEntity<CareerReportDTO> getReport(
            @PathVariable Long analysisId,
            Principal principal
    ) {
        CareerReportDTO report = recommendationService.generateReport(analysisId, principal.getName());
        return ResponseEntity.ok(report);
    }

    /**
     * Returns the analysis history for the authenticated user.
     */
    @GetMapping("/history")
    public ResponseEntity<List<Map<String, Object>>> getHistory(Principal principal) {
        List<AnalysisResult> history = recommendationService.getUserHistory(principal.getName());

        List<Map<String, Object>> simplified = history.stream()
                .map(a -> Map.<String, Object>of(
                        "id", a.getId(),
                        "jobRoleTitle", a.getJobRole().getTitle(),
                        "matchPercentage", a.getMatchPercentage(),
                        "careerReadinessScore", a.getCareerReadinessScore() != null ? a.getCareerReadinessScore() : 0,
                        "matchedSkillsCount", a.getMatchedSkills() != null ? a.getMatchedSkills().size() : 0,
                        "missingSkillsCount", a.getMissingSkills() != null ? a.getMissingSkills().size() : 0,
                        "createdAt", a.getCreatedAt().toString()
                ))
                .toList();

        return ResponseEntity.ok(simplified);
    }

    /**
     * Returns the dashboard summary for the authenticated user:
     * latest analysis, best match, total analyses count.
     */
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard(Principal principal) {
        List<AnalysisResult> history = recommendationService.getUserHistory(principal.getName());

        if (history.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "totalAnalyses", 0,
                    "message", "No analyses yet. Upload your resume to get started!"
            ));
        }

        AnalysisResult latest = history.get(0);
        AnalysisResult best = history.stream()
                .max(java.util.Comparator.comparingDouble(a -> a.getMatchPercentage() != null ? a.getMatchPercentage() : 0))
                .orElse(latest);

        double avgScore = history.stream()
                .mapToDouble(a -> a.getCareerReadinessScore() != null ? a.getCareerReadinessScore() : 0)
                .average()
                .orElse(0.0);

        return ResponseEntity.ok(Map.of(
                "totalAnalyses", history.size(),
                "latestAnalysis", Map.of(
                        "id", latest.getId(),
                        "jobRole", latest.getJobRole().getTitle(),
                        "matchPercentage", latest.getMatchPercentage(),
                        "readinessScore", latest.getCareerReadinessScore() != null ? latest.getCareerReadinessScore() : 0,
                        "createdAt", latest.getCreatedAt().toString()
                ),
                "bestMatch", Map.of(
                        "id", best.getId(),
                        "jobRole", best.getJobRole().getTitle(),
                        "matchPercentage", best.getMatchPercentage()
                ),
                "averageReadinessScore", Math.round(avgScore)
        ));
    }
    
    @DeleteMapping("/report/{analysisId}")
    public ResponseEntity<Map<String, Object>> deleteReport(
            @PathVariable Long analysisId,
            Principal principal
    ) {
        recommendationService.deleteAnalysis(analysisId, principal.getName());
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Analysis deleted successfully"
        ));
    }
}
