package com.infy.progress.config;

import com.infy.progress.entity.LearnerProgress;
import com.infy.progress.entity.ModuleCompletion;
import com.infy.progress.entity.ProgressStatus;
import com.infy.progress.repository.LearnerProgressRepository;
import com.infy.progress.repository.ModuleCompletionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final LearnerProgressRepository learnerProgressRepository;
    private final ModuleCompletionRepository moduleCompletionRepository;

    @Override
    public void run(String... args) {
        learnerProgressRepository.save(LearnerProgress.builder()
                .progressId(7001L)
                .enrollmentId(9001L)
                .userId(101L)
                .courseId(501L)
                .completionPercentage(75)
                .progressStatus(ProgressStatus.IN_PROGRESS)
                .build());

        moduleCompletionRepository.save(ModuleCompletion.builder()
                .completionId(8001L)
                .enrollmentId(9001L)
                .moduleId(1001L)
                .completed(true)
                .completedDate(LocalDate.of(2026, 3, 1))
                .build());
    }
}
