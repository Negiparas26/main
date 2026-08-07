package com.infy.enrollment.service;

import com.infy.enrollment.dto.*;

public interface EnrollmentService {
    EnrollmentResponseDTO createEnrollment(EnrollmentRequestDTO request);
    DuplicateCheckResponseDTO checkDuplicateEnrollment(Long userId, Long courseId);
    InstructorSummaryResponseDTO getInstructorSummary(Long instructorId);
}
