package com.skillgapanalyzer.repository;

import com.skillgapanalyzer.model.AnalysisResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnalysisRepository extends JpaRepository<AnalysisResult, Long> {
    List<AnalysisResult> findByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<AnalysisResult> findByIdAndUserId(Long id, Long userId);

    @Query("SELECT a FROM AnalysisResult a WHERE a.user.id = :userId ORDER BY a.createdAt DESC")
    List<AnalysisResult> findRecentByUserId(Long userId);

    @Query("SELECT a FROM AnalysisResult a WHERE a.user.id = :userId AND a.jobRole.id = :jobRoleId ORDER BY a.createdAt DESC")
    List<AnalysisResult> findByUserIdAndJobRoleId(Long userId, Long jobRoleId);
    
    void deleteByIdAndUserId(Long id, Long userId);
}
