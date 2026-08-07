package com.infy.enrollment.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InstructorSummaryResponseDTO {
    private Long instructorId;
    private long totalEnrollments;
    private long completedLearners;
    private long learnersInProgress;
}
