package com.infy.enrollment.dto;

import com.infy.enrollment.entity.EnrollmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponseDTO {
    private Long enrollmentId;
    private Long userId;
    private Long courseId;
    private LocalDate enrollmentDate;
    private EnrollmentStatus enrollmentStatus;
}
