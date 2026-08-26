package com.skillgapanalyzer.util;

import com.skillgapanalyzer.model.JobSkill;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
@Slf4j
public class SkillMatcher {

    /**
     * Computes which of the user's skills match a job role's required skills.
     */
    public List<String> getMatchedSkills(List<String> userSkills, List<JobSkill> jobSkills) {
        if (userSkills == null || jobSkills == null) return Collections.emptyList();

        Set<String> normalizedUserSkills = userSkills.stream()
                .map(s -> s.toLowerCase().trim())
                .collect(Collectors.toSet());

        return jobSkills.stream()
                .map(js -> js.getSkill().getName())
                .filter(skillName -> normalizedUserSkills.contains(skillName.toLowerCase().trim()))
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Computes which required skills are missing from user's profile.
     */
    public List<String> getMissingSkills(List<String> userSkills, List<JobSkill> jobSkills) {
        if (jobSkills == null) return Collections.emptyList();

        Set<String> normalizedUserSkills = userSkills == null ? Collections.emptySet() :
                userSkills.stream()
                        .map(s -> s.toLowerCase().trim())
                        .collect(Collectors.toSet());

        return jobSkills.stream()
                .filter(js -> "REQUIRED".equalsIgnoreCase(js.getImportance()))
                .map(js -> js.getSkill().getName())
                .filter(skillName -> !normalizedUserSkills.contains(skillName.toLowerCase().trim()))
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Calculates match percentage: matched / total required skills * 100
     */
    public double calculateMatchPercentage(List<String> matchedSkills, List<JobSkill> jobSkills) {
        if (jobSkills == null || jobSkills.isEmpty()) return 0.0;

        long requiredCount = jobSkills.stream()
                .filter(js -> "REQUIRED".equalsIgnoreCase(js.getImportance()))
                .count();

        if (requiredCount == 0) return 100.0;

        long matchedRequiredCount = matchedSkills.stream()
                .filter(ms -> jobSkills.stream()
                        .filter(js -> "REQUIRED".equalsIgnoreCase(js.getImportance()))
                        .anyMatch(js -> js.getSkill().getName().equalsIgnoreCase(ms)))
                .count();

        double percentage = (double) matchedRequiredCount / requiredCount * 100;
        return Math.round(percentage * 10.0) / 10.0;
    }

    /**
     * Calculates a career readiness score (0-100) based on match and bonus for preferred skills.
     */
    public int calculateCareerReadinessScore(List<String> userSkills, List<JobSkill> jobSkills) {
        if (jobSkills == null || jobSkills.isEmpty()) return 0;

        Set<String> normalizedUserSkills = userSkills == null ? Collections.emptySet() :
                userSkills.stream()
                        .map(s -> s.toLowerCase().trim())
                        .collect(Collectors.toSet());

        long requiredTotal = jobSkills.stream().filter(js -> "REQUIRED".equalsIgnoreCase(js.getImportance())).count();
        long preferredTotal = jobSkills.stream().filter(js -> "PREFERRED".equalsIgnoreCase(js.getImportance())).count();

        long requiredMatched = jobSkills.stream()
                .filter(js -> "REQUIRED".equalsIgnoreCase(js.getImportance()))
                .filter(js -> normalizedUserSkills.contains(js.getSkill().getName().toLowerCase()))
                .count();

        long preferredMatched = jobSkills.stream()
                .filter(js -> "PREFERRED".equalsIgnoreCase(js.getImportance()))
                .filter(js -> normalizedUserSkills.contains(js.getSkill().getName().toLowerCase()))
                .count();

        double requiredScore = requiredTotal > 0 ? (double) requiredMatched / requiredTotal * 80 : 80;
        double preferredScore = preferredTotal > 0 ? (double) preferredMatched / preferredTotal * 20 : 0;

        return (int) Math.round(requiredScore + preferredScore);
    }
}
