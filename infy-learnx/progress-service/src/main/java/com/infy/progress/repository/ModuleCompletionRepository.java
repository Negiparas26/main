package com.infy.progress.repository;

import com.infy.progress.entity.ModuleCompletion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModuleCompletionRepository extends JpaRepository<ModuleCompletion, Long> {
    List<ModuleCompletion> findByEnrollmentId(Long enrollmentId);
    Optional<ModuleCompletion> findByEnrollmentIdAndModuleId(Long enrollmentId, Long moduleId);
}
