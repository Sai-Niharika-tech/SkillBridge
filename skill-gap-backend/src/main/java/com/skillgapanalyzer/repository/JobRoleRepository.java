package com.skillgapanalyzer.repository;

import com.skillgapanalyzer.model.JobRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobRoleRepository extends JpaRepository<JobRole, Long> {
    Optional<JobRole> findByTitleIgnoreCase(String title);
    List<JobRole> findByIndustry(String industry);
    List<JobRole> findByLevel(String level);

    @Query("SELECT jr FROM JobRole jr LEFT JOIN FETCH jr.jobSkills js LEFT JOIN FETCH js.skill WHERE jr.id = :id")
    Optional<JobRole> findByIdWithSkills(Long id);

    @Query("SELECT DISTINCT jr.industry FROM JobRole jr WHERE jr.industry IS NOT NULL")
    List<String> findAllIndustries();
}
