package com.infy.assessment.service;

import com.infy.assessment.dto.AssessmentAttemptRequestDTO;
import com.infy.assessment.dto.AssessmentAttemptResponseDTO;
import com.infy.assessment.dto.ScoreResponseDTO;

public interface AssessmentService {
    AssessmentAttemptResponseDTO submitAttempt(Long assessmentId, AssessmentAttemptRequestDTO request);
    ScoreResponseDTO getScore(Long assessmentId, Long userId);
}
