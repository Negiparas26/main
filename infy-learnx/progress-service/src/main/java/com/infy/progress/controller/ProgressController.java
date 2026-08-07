package com.infy.progress.controller;

import com.infy.progress.dto.ApiResponse;
import com.infy.progress.dto.ProgressResponseDTO;
import com.infy.progress.dto.ProgressUpdateRequestDTO;
import com.infy.progress.service.ProgressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @PutMapping
    public ResponseEntity<ApiResponse<ProgressResponseDTO>> updateProgress(
            @Valid @RequestBody ProgressUpdateRequestDTO request) {
        ProgressResponseDTO response = progressService.updateProgress(request);
        return ResponseEntity.ok(ApiResponse.<ProgressResponseDTO>builder()
                .success(true)
                .message("Learner progress updated successfully.")
                .data(response)
                .build());
    }

    @GetMapping("/{userId}/{courseId}")
    public ResponseEntity<ApiResponse<ProgressResponseDTO>> getLearnerProgress(
            @PathVariable Long userId,
            @PathVariable Long courseId) {
        ProgressResponseDTO response = progressService.getLearnerProgress(userId, courseId);
        return ResponseEntity.ok(ApiResponse.<ProgressResponseDTO>builder()
                .success(true)
                .message("Learner progress retrieved successfully.")
                .data(response)
                .build());
    }
}
