package com.infy.progress.service;

import com.infy.progress.dto.ProgressResponseDTO;
import com.infy.progress.dto.ProgressUpdateRequestDTO;
import com.infy.progress.entity.LearnerProgress;
import com.infy.progress.entity.ModuleCompletion;
import com.infy.progress.entity.ProgressStatus;
import com.infy.progress.exception.LearnerNotEnrolledException;
import com.infy.progress.exception.ProgressNotFoundException;
import com.infy.progress.exception.ServiceUnavailableException;
import com.infy.progress.repository.LearnerProgressRepository;
import com.infy.progress.repository.ModuleCompletionRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProgressServiceImpl implements ProgressService {

    private final LearnerProgressRepository learnerProgressRepository;
    private final ModuleCompletionRepository moduleCompletionRepository;

    @Override
    public ProgressResponseDTO updateProgress(ProgressUpdateRequestDTO request) {
        LearnerProgress progress = learnerProgressRepository.findByEnrollmentId(request.getEnrollmentId())
                .orElseThrow(() -> new LearnerNotEnrolledException("No enrollment progress found for enrollment ID: " + request.getEnrollmentId()));

        progress.setCompletionPercentage(request.getCompletionPercentage());
        if (request.getCompletionPercentage() == 100) {
            progress.setProgressStatus(ProgressStatus.COMPLETED);
        } else if (request.getCompletionPercentage() > 0) {
            progress.setProgressStatus(ProgressStatus.IN_PROGRESS);
        } else {
            progress.setProgressStatus(ProgressStatus.NOT_STARTED);
        }

        // Record module completion
        Optional<ModuleCompletion> moduleCompOpt = moduleCompletionRepository.findByEnrollmentIdAndModuleId(request.getEnrollmentId(), request.getModuleId());
        if (moduleCompOpt.isPresent()) {
            ModuleCompletion mc = moduleCompOpt.get();
            mc.setCompleted(true);
            mc.setCompletedDate(LocalDate.now());
            moduleCompletionRepository.save(mc);
        } else {
            moduleCompletionRepository.save(ModuleCompletion.builder()
                    .enrollmentId(request.getEnrollmentId())
                    .moduleId(request.getModuleId())
                    .completed(true)
                    .completedDate(LocalDate.now())
                    .build());
        }

        LearnerProgress saved = learnerProgressRepository.save(progress);
        return mapToDTO(saved);
    }

    @Override
    public ProgressResponseDTO getLearnerProgress(Long userId, Long courseId) {
        LearnerProgress progress = learnerProgressRepository.findByUserIdAndCourseId(userId, courseId)
                .orElseThrow(() -> new ProgressNotFoundException("Progress record not found for user ID: " + userId + " and course ID: " + courseId));
        return mapToDTO(progress);
    }

    @CircuitBreaker(name = "enrollmentService", fallbackMethod = "enrollmentFallback")
    public void verifyEnrollment(Long enrollmentId) {
        // Inter-service call validation to enrollment-service if needed
    }

    public void enrollmentFallback(Long enrollmentId, Throwable t) {
        throw new ServiceUnavailableException("Unable to retrieve learner progress.");
    }

    private ProgressResponseDTO mapToDTO(LearnerProgress progress) {
        return ProgressResponseDTO.builder()
                .progressId(progress.getProgressId())
                .enrollmentId(progress.getEnrollmentId())
                .userId(progress.getUserId())
                .courseId(progress.getCourseId())
                .completionPercentage(progress.getCompletionPercentage())
                .progressStatus(progress.getProgressStatus())
                .build();
    }
}
