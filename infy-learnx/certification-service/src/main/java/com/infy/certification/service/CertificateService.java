package com.infy.certification.service;

import com.infy.certification.dto.CertificateRequestDTO;
import com.infy.certification.dto.CertificateResponseDTO;

import java.util.List;

public interface CertificateService {
    CertificateResponseDTO issueCertificate(CertificateRequestDTO request);
    List<CertificateResponseDTO> getCertificatesByUserId(Long userId);
}
