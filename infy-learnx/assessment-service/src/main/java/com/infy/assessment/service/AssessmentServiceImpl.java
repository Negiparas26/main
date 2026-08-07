package com.infy.assessment.service;

import com.infy.assessment.dto.AssessmentAttemptRequestDTO;
import com.infy.assessment.dto.AssessmentAttemptResponseDTO;
import com.infy.assessment.dto.ScoreResponseDTO;
import com.infy.assessment.entity.Assessment;
import com.infy.assessment.entity.AssessmentAttempt;
import com.infy.assessment.entity.AssessmentAttemptStatus;
import com.infy.assessment.enums.AsssessmentAttemptStatus;
import com.infy.assessment.exception.AssessmentNotFoundException;
import com.infy.assessment.exception.ServiceUnavailableException;
import com.infy.assessment.repository.AssessmentAttemptRepository;
import com.infy.assessment.repository.AssessmentRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AssessmentServiceImpl implements AssessmentService {

    private  AssessmentRepository assessmentRepository;
    private  AssessmentAttemptRepository attemptRepository;
    private  RestTemplate restTemplate;

    @Override
    public AssessmentAttemptResponseDTO submitAttempt(Long assessmentId, AssessmentAttemptRequestDTO request) {
        Assessment assessment = assessmentRepository.findById(assessmentId)
                .orElseThrow(() -> new AssessmentNotFoundException("Assessment not found with ID: " + assessmentId));

        // Calculate score based on answers count * 20 (sample scoring logic)
        int calculatedScore = Math.min(100, request.getAnswers().size() * 25);
        AsssessmentAttemptStatus status = calculatedScore >= assessment.getPassingScore()
                ? AssessmentAttemptStatus.PASSED
                : AssessmentAttemptStatus.FAILED;

        AssessmentAttempt attempt = AssessmentAttempt.builder()
                .userId(request.getUserId())
                .assessmentId(assessmentId)
                .courseId(request.getCourseId())
                .score(calculatedScore)
                .attemptStatus(status)
                .attemptTime(LocalDateTime.now())
                .build();

        AssessmentAttempt saved = attemptRepository.save(attempt);
        return mapToDTO(saved);
    }

    @Override
    public ScoreResponseDTO getScore(Long assessmentId, Long userId) {
        AssessmentAttempt attempt = attemptRepository.findByAssessmentIdAndUserId(assessmentId, userId)
                .orElseThrow(() -> new AssessmentNotFoundException("Assessment attempt not found for assessment ID: " + assessmentId + " and user ID: " + userId));

        return ScoreResponseDTO.builder()
                .assessmentId(attempt.getAssessmentId())
                .userId(attempt.getUserId())
                .score(attempt.getScore())
                .status(attempt.getAttemptStatus())
                .build();
    }

    @CircuitBreaker(name = "enrollmentService", fallbackMethod = "enrollmentFallback")
    public void verifyEnrollment(Long userId, Long courseId) {
        // Circuit breaker protected inter-service validation call
    }

    public void enrollmentFallback(Long userId, Long courseId, Throwable t) {
        throw new ServiceUnavailableException("Assessment service is currently unavailable.");
    }

    private AssessmentAttemptResponseDTO mapToDTO(AssessmentAttempt attempt) {
        return AssessmentAttemptResponseDTO.builder()
                .attemptId(attempt.getAttemptId())
                .userId(attempt.getUserId())
                .assessmentId(attempt.getAssessmentId())
                .courseId(attempt.getCourseId())
                .score(attempt.getScore())
                .attemptStatus(attempt.getAttemptStatus())
                .build();
    }
}
