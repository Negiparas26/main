package com.infy.enrollment.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentRequestDTO {
    @NotNull(message = "userId is mandatory")
    @Positive(message = "userId must be positive")
    private Long userId;

    @NotNull(message = "courseId is mandatory")
    @Positive(message = "courseId must be positive")
    private Long courseId;
}
