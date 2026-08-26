package com.skillgapanalyzer.controller;

import com.skillgapanalyzer.dto.ResumeUploadRequest;
import com.skillgapanalyzer.dto.SkillGapResponse;
import com.skillgapanalyzer.model.User;
import com.skillgapanalyzer.service.AuthService;
import com.skillgapanalyzer.service.ResumeService;
import com.skillgapanalyzer.service.SkillGapService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
@Slf4j
public class ResumeController {

    private final ResumeService resumeService;
    private final SkillGapService skillGapService;
    private final AuthService authService;

    /**
     * Upload a PDF resume and extract skills from it.
     * Returns extracted skills WITHOUT running analysis (user selects job role next).
     */
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> uploadResume(
            @RequestPart("file") MultipartFile file,
            Principal principal
    ) {
        try {
            log.info("Resume upload from user={}, file={}", principal.getName(), file.getOriginalFilename());
            List<String> extractedSkills = resumeService.extractSkillsFromResume(file);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "extractedSkills", extractedSkills,
                    "count", extractedSkills.size(),
                    "message", "Skills extracted successfully"
            ));
        } catch (IOException e) {
            log.error("Resume parsing failed: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Failed to parse resume: " + e.getMessage()
            ));
        }
    }

    /**
     * Upload resume AND immediately run skill gap analysis against a job role.
     */
    @PostMapping(value = "/upload-and-analyze", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<SkillGapResponse> uploadAndAnalyze(
            @RequestPart("file") MultipartFile file,
            @RequestParam("jobRoleId") Long jobRoleId,
            Principal principal
    ) {
        try {
            User user = authService.getCurrentUser(principal.getName());
            List<String> skills = resumeService.extractSkillsFromResume(file);
            SkillGapResponse response = skillGapService.analyze(user, skills, jobRoleId);
            return ResponseEntity.ok(response);
        } catch (IOException e) {
            log.error("Upload and analyze failed: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Run skill gap analysis using manually entered skills.
     */
    @PostMapping("/analyze-manual")
    public ResponseEntity<SkillGapResponse> analyzeManualSkills(
            @RequestBody ResumeUploadRequest request,
            Principal principal
    ) {
        User user = authService.getCurrentUser(principal.getName());
        List<String> normalizedSkills = resumeService.processManualSkills(request.getManualSkills());
        SkillGapResponse response = skillGapService.analyze(user, normalizedSkills, request.getJobRoleId());
        return ResponseEntity.ok(response);
    }

    /**
     * Run analysis with a pre-extracted list of skills + chosen job role.
     */
    @PostMapping("/analyze")
    public ResponseEntity<SkillGapResponse> analyzeSkills(
            @RequestBody Map<String, Object> body,
            Principal principal
    ) {
        User user = authService.getCurrentUser(principal.getName());

        @SuppressWarnings("unchecked")
        List<String> skills = (List<String>) body.get("skills");
        Long jobRoleId = Long.parseLong(body.get("jobRoleId").toString());

        List<String> normalizedSkills = resumeService.processManualSkills(skills);
        SkillGapResponse response = skillGapService.analyze(user, normalizedSkills, jobRoleId);
        return ResponseEntity.ok(response);
    }
}
