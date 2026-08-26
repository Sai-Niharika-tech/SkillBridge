package com.skillgapanalyzer.controller;

import com.skillgapanalyzer.model.JobRole;
//import com.skillgapanalyzer.model.JobSkill;
import com.skillgapanalyzer.service.JobRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
//import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/job-roles")
@RequiredArgsConstructor
public class JobRoleController {

    private final JobRoleService jobRoleService;

    /**
     * Returns all available job roles. Public endpoint.
     */
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllJobRoles() {
        List<Map<String, Object>> roles = jobRoleService.getAllJobRoles().stream()
                .map(jr -> Map.<String, Object>of(
                        "id", jr.getId(),
                        "title", jr.getTitle(),
                        "description", jr.getDescription() != null ? jr.getDescription() : "",
                        "industry", jr.getIndustry() != null ? jr.getIndustry() : "",
                        "level", jr.getLevel() != null ? jr.getLevel() : ""
                ))
                .toList();
        return ResponseEntity.ok(roles);
    }

    /**
     * Returns a specific job role with its required and preferred skills.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getJobRoleDetails(@PathVariable Long id) {
        JobRole jobRole = jobRoleService.getJobRoleWithSkills(id);

        List<Map<String, Object>> skills = jobRole.getJobSkills().stream()
                .map(js -> Map.<String, Object>of(
                        "skillId", js.getSkill().getId(),
                        "name", js.getSkill().getName(),
                        "category", js.getSkill().getCategory() != null ? js.getSkill().getCategory() : "",
                        "importance", js.getImportance() != null ? js.getImportance() : "REQUIRED"
                ))
                .toList();

        List<String> requiredSkills = jobRole.getJobSkills().stream()
                .filter(js -> "REQUIRED".equalsIgnoreCase(js.getImportance()))
                .map(js -> js.getSkill().getName())
                .toList();

        List<String> preferredSkills = jobRole.getJobSkills().stream()
                .filter(js -> "PREFERRED".equalsIgnoreCase(js.getImportance()))
                .map(js -> js.getSkill().getName())
                .toList();

        return ResponseEntity.ok(Map.of(
                "id", jobRole.getId(),
                "title", jobRole.getTitle(),
                "description", jobRole.getDescription() != null ? jobRole.getDescription() : "",
                "industry", jobRole.getIndustry() != null ? jobRole.getIndustry() : "",
                "level", jobRole.getLevel() != null ? jobRole.getLevel() : "",
                "skills", skills,
                "requiredSkills", requiredSkills,
                "preferredSkills", preferredSkills,
                "totalSkills", skills.size()
        ));
    }

    /**
     * Returns all distinct industries.
     */
    @GetMapping("/industries")
    public ResponseEntity<List<String>> getIndustries() {
        return ResponseEntity.ok(jobRoleService.getAllIndustries());
    }

    /**
     * Filters job roles by industry.
     */
    @GetMapping("/by-industry/{industry}")
    public ResponseEntity<List<JobRole>> getByIndustry(@PathVariable String industry) {
        return ResponseEntity.ok(jobRoleService.getJobRolesByIndustry(industry));
    }
}
