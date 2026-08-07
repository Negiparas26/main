package com.infy.course.service;

import com.infy.course.dto.CourseApprovalRequestDTO;
import com.infy.course.dto.CourseResponseDTO;
import com.infy.course.entity.CourseApprovalStatusEnum;

import java.util.List;

public interface CourseService {
    List<CourseResponseDTO> getAllCourses(CourseApprovalStatusEnum status);
    CourseResponseDTO getCourseById(Long courseId);
    CourseResponseDTO approveOrRejectCourse(Long courseId, CourseApprovalRequestDTO request);
}
