package com.infy.assessment.dto;

import com.infy.assessment.entity.AssessmentAttemptStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentAttemptResponseDTO {
    private Long attemptId;
    private Long userId;
    private Long assessmentId;
    private Long courseId;
    private Integer score;
    private AssessmentAttemptStatus attemptStatus;
}
