package com.infy.enrollment.config;

import com.infy.enrollment.entity.Enrollment;
import com.infy.enrollment.entity.EnrollmentStatus;
import com.infy.enrollment.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final EnrollmentRepository enrollmentRepository;

    @Override
    public void run(String... args) {
        enrollmentRepository.save(Enrollment.builder()
                .enrollmentId(9001L)
                .userId(101L)
                .courseId(501L)
                .enrollmentDate(LocalDate.of(2026, 2, 1))
                .enrollmentStatus(EnrollmentStatus.ACTIVE)
                .build());
    }
}
