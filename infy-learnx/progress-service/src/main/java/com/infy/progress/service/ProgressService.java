package com.infy.progress.service;

import com.infy.progress.dto.ProgressResponseDTO;
import com.infy.progress.dto.ProgressUpdateRequestDTO;

public interface ProgressService {
    ProgressResponseDTO updateProgress(ProgressUpdateRequestDTO request);
    ProgressResponseDTO getLearnerProgress(Long userId, Long courseId);
}
