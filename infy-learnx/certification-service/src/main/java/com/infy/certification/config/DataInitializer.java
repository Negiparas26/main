package com.infy.certification.config;

import com.infy.certification.entity.Certificate;
import com.infy.certification.entity.CertificateStatus;
import com.infy.certification.repository.CertificateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CertificateRepository certificateRepository;

    @Override
    public void run(String... args) {
        certificateRepository.save(Certificate.builder()
                .certificateId(10001L)
                .userId(101L)
                .courseId(501L)
                .issueDate(LocalDate.of(2026, 4, 1))
                .certificateStatus(CertificateStatus.ISSUED)
                .build());
    }
}
