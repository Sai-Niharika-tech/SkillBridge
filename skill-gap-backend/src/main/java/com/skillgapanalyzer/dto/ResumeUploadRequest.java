package com.skillgapanalyzer.dto;

import lombok.Data;

import java.util.List;

@Data
public class ResumeUploadRequest {
    // Used when user manually enters skills (no file upload)
    private List<String> manualSkills;
    private Long jobRoleId;
}
