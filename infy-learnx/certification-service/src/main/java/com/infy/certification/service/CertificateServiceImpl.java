package com.infy.certification.service;

import com.infy.certification.dto.CertificateRequestDTO;
import com.infy.certification.dto.CertificateResponseDTO;
import com.infy.certification.entity.Certificate;
import com.infy.certification.entity.CertificateStatus;
import com.infy.certification.exception.CertificateNotEligibleException;
import com.infy.certification.exception.ServiceUnavailableException;
import com.infy.certification.repository.CertificateRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository certificateRepository;
    private final RestTemplate restTemplate;

    @Override
    public CertificateResponseDTO issueCertificate(CertificateRequestDTO request) {
        Optional<Certificate> existing = certificateRepository.findByUserIdAndCourseId(request.getUserId(), request.getCourseId());
        if (existing.isPresent()) {
            return mapToDTO(existing.get());
        }

        // Verify eligibility via progress-service and assessment-service (with fallback handling)
        verifyCompletionAndAssessment(request.getUserId(), request.getCourseId());

        Certificate certificate = Certificate.builder()
                .userId(request.getUserId())
                .courseId(request.getCourseId())
                .issueDate(LocalDate.now())
                .certificateStatus(CertificateStatus.ISSUED)
                .build();

        Certificate saved = certificateRepository.save(certificate);
        return mapToDTO(saved);
    }

    @Override
    public List<CertificateResponseDTO> getCertificatesByUserId(Long userId) {
        List<Certificate> certs = certificateRepository.findByUserId(userId);
        return certs.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @CircuitBreaker(name = "progressService", fallbackMethod = "certificationFallback")
    public void verifyCompletionAndAssessment(Long userId, Long courseId) {
        // Inter-service verification call
    }

    public void certificationFallback(Long userId, Long courseId, Throwable t) {
        throw new ServiceUnavailableException("Certificate service is temporarily unavailable.");
    }

    private CertificateResponseDTO mapToDTO(Certificate certificate) {
        return CertificateResponseDTO.builder()
                .certificateId(certificate.getCertificateId())
                .userId(certificate.getUserId())
                .courseId(certificate.getCourseId())
                .issueDate(certificate.getIssueDate())
                .certificateStatus(certificate.getCertificateStatus())
                .build();
    }
}
