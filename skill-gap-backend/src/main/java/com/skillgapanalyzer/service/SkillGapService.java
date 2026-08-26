package com.skillgapanalyzer.service;

import com.skillgapanalyzer.ai.AIResponseParser;
import com.skillgapanalyzer.ai.GeminiClient;
import com.skillgapanalyzer.ai.PromptBuilder;
import com.skillgapanalyzer.dto.SkillGapResponse;
import com.skillgapanalyzer.model.AnalysisResult;
import com.skillgapanalyzer.model.JobRole;
import com.skillgapanalyzer.model.User;
import com.skillgapanalyzer.repository.AnalysisRepository;
import com.skillgapanalyzer.util.SkillMatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SkillGapService {

    private final JobRoleService jobRoleService;
    private final SkillMatcher skillMatcher;
    private final GeminiClient geminiClient;
    private final PromptBuilder promptBuilder;
    private final AIResponseParser aiResponseParser;
    private final AnalysisRepository analysisRepository;

    /**
     * Core method: performs full skill gap analysis for a user against a job role.
     */
    @Transactional
    public SkillGapResponse analyze(User user, List<String> userSkills, Long jobRoleId) {
        log.info("Starting skill gap analysis for user={}, jobRoleId={}", user.getUsername(), jobRoleId);

        // 1. Load job role with required skills
        JobRole jobRole = jobRoleService.getJobRoleWithSkills(jobRoleId);

        // 2. Compute matched and missing skills
        List<String> matchedSkills = skillMatcher.getMatchedSkills(userSkills, jobRole.getJobSkills());
        List<String> missingSkills = skillMatcher.getMissingSkills(userSkills, jobRole.getJobSkills());
        double matchPercentage = skillMatcher.calculateMatchPercentage(matchedSkills, jobRole.getJobSkills());
        int readinessScore = skillMatcher.calculateCareerReadinessScore(userSkills, jobRole.getJobSkills());

        log.info("Match: {}%, Readiness: {}, Matched: {}, Missing: {}",
                matchPercentage, readinessScore, matchedSkills.size(), missingSkills.size());

        // 3. Get AI recommendations
        AIResponseParser.AIAnalysisResult aiResult = getAIRecommendations(
                jobRole.getTitle(), matchedSkills, missingSkills, matchPercentage
        );

        // 4. Persist result
        AnalysisResult saved = saveAnalysisResult(
                user, jobRole, matchPercentage, readinessScore,
                matchedSkills, missingSkills, aiResult
        );

        // 5. Build and return response
        return SkillGapResponse.builder()
                .analysisId(saved.getId())
                .jobRoleTitle(jobRole.getTitle())
                .matchPercentage(matchPercentage)
                .careerReadinessScore(readinessScore)
                .userSkills(userSkills)
                .matchedSkills(matchedSkills)
                .missingSkills(missingSkills)
                .suggestedCourses(aiResult.getCourses())
                .projectRecommendations(aiResult.getProjectRecommendations())
                .learningRoadmap(aiResult.getLearningRoadmap())
                .aiInsights(aiResult.getInsights())
                .build();
    }

    private AIResponseParser.AIAnalysisResult getAIRecommendations(
            String jobRoleTitle,
            List<String> matchedSkills,
            List<String> missingSkills,
            double matchPercentage
    ) {
        try {
            String prompt = promptBuilder.buildSkillGapAnalysisPrompt(
                    jobRoleTitle, matchedSkills, missingSkills, matchPercentage
            );
            String aiResponse = geminiClient.generateContent(prompt);
            return aiResponseParser.parseAnalysisResponse(aiResponse);
        } catch (Exception e) {
            log.warn("AI recommendation generation failed: {}", e.getMessage());
            return AIResponseParser.AIAnalysisResult.empty();
        }
    }

    private AnalysisResult saveAnalysisResult(
            User user, JobRole jobRole,
            double matchPercentage, int readinessScore,
            List<String> matchedSkills, List<String> missingSkills,
            AIResponseParser.AIAnalysisResult aiResult
    ) {
        AnalysisResult result = AnalysisResult.builder()
                .user(user)
                .jobRole(jobRole)
                .matchPercentage(matchPercentage)
                .careerReadinessScore(readinessScore)
                .matchedSkills(matchedSkills)
                .missingSkills(missingSkills)
                .aiRecommendations(aiResult.getInsights() + "\n\n" + aiResult.getLearningRoadmap())
                .build();

        return analysisRepository.save(result);
    }

    /**
     * Retrieves previous analyses for a user.
     */
    public List<AnalysisResult> getAnalysisHistory(Long userId) {
        return analysisRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    /**
     * Retrieves a specific analysis for a user.
     */
    public AnalysisResult getAnalysisById(Long analysisId, Long userId) {
        return analysisRepository.findByIdAndUserId(analysisId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Analysis not found: " + analysisId));
    }
    
 // Delete analysis
    @Transactional
    public void deleteAnalysis(Long analysisId, Long userId) {
        analysisRepository.deleteByIdAndUserId(analysisId, userId);
    }
    
}
