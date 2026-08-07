package com.infy.assessment.repository;

import com.infy.assessment.entity.AssessmentAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssessmentAttemptRepository extends JpaRepository<AssessmentAttempt, Long> {
    Optional<AssessmentAttempt> findByAssessmentIdAndUserId(Long assessmentId, Long userId);
    List<AssessmentAttempt> findByUserIdAndCourseId(Long userId, Long courseId);
}
