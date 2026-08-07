package com.infy.enrollment.repository;

import com.infy.enrollment.entity.Enrollment;
import com.infy.enrollment.entity.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByUserIdAndCourseId(Long userId, Long courseId);
    List<Enrollment> findByCourseId(Long courseId);
    List<Enrollment> findByCourseIdIn(List<Long> courseIds);
    long countByCourseIdInAndEnrollmentStatus(List<Long> courseIds, EnrollmentStatus status);
}
