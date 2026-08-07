package com.infy.enrollment.controller;

import com.infy.enrollment.dto.*;
import com.infy.enrollment.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/enrollments")
    public ResponseEntity<ApiResponse<EnrollmentResponseDTO>> createEnrollment(
            @Valid @RequestBody EnrollmentRequestDTO request) {
        EnrollmentResponseDTO response = enrollmentService.createEnrollment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<EnrollmentResponseDTO>builder()
                .success(true)
                .message("Enrollment completed successfully.")
                .data(response)
                .build());
    }

    @GetMapping("/enrollments/check")
    public ResponseEntity<ApiResponse<DuplicateCheckResponseDTO>> checkDuplicateEnrollment(
            @RequestParam Long userId,
            @RequestParam Long courseId) {
        DuplicateCheckResponseDTO result = enrollmentService.checkDuplicateEnrollment(userId, courseId);
        return ResponseEntity.ok(ApiResponse.<DuplicateCheckResponseDTO>builder()
                .success(true)
                .message(result.isEnrolled() ? "Enrollment exists" : "Enrollment not found")
                .data(result)
                .build());
    }

    @GetMapping("/instructors/{instructorId}/courses/summary")
    public ResponseEntity<ApiResponse<InstructorSummaryResponseDTO>> getInstructorSummary(
            @PathVariable Long instructorId) {
        InstructorSummaryResponseDTO summary = enrollmentService.getInstructorSummary(instructorId);
        return ResponseEntity.ok(ApiResponse.<InstructorSummaryResponseDTO>builder()
                .success(true)
                .message("Instructor summary retrieved successfully.")
                .data(summary)
                .build());
    }
}
