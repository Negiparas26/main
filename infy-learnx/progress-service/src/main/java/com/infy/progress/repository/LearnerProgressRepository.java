package com.infy.progress.repository;

import com.infy.progress.entity.LearnerProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LearnerProgressRepository extends JpaRepository<LearnerProgress, Long> {
    Optional<LearnerProgress> findByEnrollmentId(Long enrollmentId);
    Optional<LearnerProgress> findByUserIdAndCourseId(Long userId, Long courseId);
}
