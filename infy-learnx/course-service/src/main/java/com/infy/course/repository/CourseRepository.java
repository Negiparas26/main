package com.infy.course.repository;

import com.infy.course.entity.Course;
import com.infy.course.entity.CourseApprovalStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByApprovalStatus(CourseApprovalStatusEnum approvalStatus);
    List<Course> findByInstructorId(Long instructorId);
}
