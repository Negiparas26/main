package com.infy.assessment.controller;

import com.infy.assessment.dto.ApiResponse;
import com.infy.assessment.dto.AssessmentAttemptRequestDTO;
import com.infy.assessment.dto.AssessmentAttemptResponseDTO;
import com.infy.assessment.dto.ScoreResponseDTO;
import com.infy.assessment.service.AssessmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assessments")
@RequiredArgsConstructor
public class AssessmentController {

    private final AssessmentService assessmentService;

    @PostMapping("/{assessmentId}/attempts")
    public ResponseEntity<ApiResponse<AssessmentAttemptResponseDTO>> submitAttempt(
            @PathVariable Long assessmentId,
            @Valid @RequestBody AssessmentAttemptRequestDTO request) {
        AssessmentAttemptResponseDTO response = assessmentService.submitAttempt(assessmentId, request);
        return ResponseEntity.ok(ApiResponse.<AssessmentAttemptResponseDTO>builder()
                .success(true)
                .message("Assessment attempt submitted successfully.")
                .data(response)
                .build());
    }

    @GetMapping("/{assessmentId}/score/{userId}")
    public ResponseEntity<ApiResponse<ScoreResponseDTO>> getScore(
            @PathVariable Long assessmentId,
            @PathVariable Long userId) {
        ScoreResponseDTO score = assessmentService.getScore(assessmentId, userId);
        return ResponseEntity.ok(ApiResponse.<ScoreResponseDTO>builder()
                .success(true)
                .message("Assessment score retrieved successfully.")
                .data(score)
                .build());
    }
}
