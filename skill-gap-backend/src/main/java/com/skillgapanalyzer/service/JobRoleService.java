package com.skillgapanalyzer.service;

import com.skillgapanalyzer.model.JobRole;
import com.skillgapanalyzer.repository.JobRoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobRoleService {

    private final JobRoleRepository jobRoleRepository;

    public List<JobRole> getAllJobRoles() {
        return jobRoleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public JobRole getJobRoleWithSkills(Long id) {
        return jobRoleRepository.findByIdWithSkills(id)
                .orElseThrow(() -> new IllegalArgumentException("Job role not found with id: " + id));
    }

    public JobRole getJobRoleById(Long id) {
        return jobRoleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Job role not found with id: " + id));
    }

    public List<String> getAllIndustries() {
        return jobRoleRepository.findAllIndustries();
    }

    public List<JobRole> getJobRolesByIndustry(String industry) {
        return jobRoleRepository.findByIndustry(industry);
    }
}
