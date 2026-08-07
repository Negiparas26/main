package com.infy.course.controller;

import com.infy.course.dto.ApiResponse;
import com.infy.course.dto.CourseApprovalRequestDTO;
import com.infy.course.dto.CourseResponseDTO;
import com.infy.course.entity.CourseApprovalStatusEnum;
import com.infy.course.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CourseResponseDTO>>> getCourseCatalog(
            @RequestParam(required = false) CourseApprovalStatusEnum status) {
        List<CourseResponseDTO> courses = courseService.getAllCourses(status);
        return ResponseEntity.ok(ApiResponse.<List<CourseResponseDTO>>builder()
                .success(true)
                .message("Course catalog retrieved successfully.")
                .data(courses)
                .build());
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> getCourseDetails(@PathVariable Long courseId) {
        CourseResponseDTO course = courseService.getCourseById(courseId);
        return ResponseEntity.ok(ApiResponse.<CourseResponseDTO>builder()
                .success(true)
                .message("Course details retrieved successfully.")
                .data(course)
                .build());
    }

    @PostMapping("/{courseId}/approval")
    public ResponseEntity<ApiResponse<CourseResponseDTO>> approveOrRejectCourse(
            @PathVariable Long courseId,
            @Valid @RequestBody CourseApprovalRequestDTO request) {
        CourseResponseDTO updatedCourse = courseService.approveOrRejectCourse(courseId, request);
        return ResponseEntity.ok(ApiResponse.<CourseResponseDTO>builder()
                .success(true)
                .message("Course approval status updated successfully.")
                .data(updatedCourse)
                .build());
    }
}
