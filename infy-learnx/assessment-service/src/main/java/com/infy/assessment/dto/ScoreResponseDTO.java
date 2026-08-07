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
public class ScoreResponseDTO {
    private Long assessmentId;
    private Long userId;
    private Integer score;
    private AssessmentAttemptStatus status;
}
