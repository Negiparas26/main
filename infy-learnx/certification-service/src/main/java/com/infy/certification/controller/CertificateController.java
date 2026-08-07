package com.infy.certification.controller;

import com.infy.certification.dto.ApiResponse;
import com.infy.certification.dto.CertificateRequestDTO;
import com.infy.certification.dto.CertificateResponseDTO;
import com.infy.certification.service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService certificateService;

    @PostMapping("/certificates")
    public ResponseEntity<ApiResponse<CertificateResponseDTO>> issueCertificate(
            @Valid @RequestBody CertificateRequestDTO request) {
        CertificateResponseDTO response = certificateService.issueCertificate(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<CertificateResponseDTO>builder()
                .success(true)
                .message("Certificate issued successfully.")
                .data(response)
                .build());
    }

    @GetMapping("/certificates/{userId}")
    public ResponseEntity<ApiResponse<List<CertificateResponseDTO>>> getCertificates(@PathVariable Long userId) {
        List<CertificateResponseDTO> certificates = certificateService.getCertificatesByUserId(userId);
        return ResponseEntity.ok(ApiResponse.<List<CertificateResponseDTO>>builder()
                .success(true)
                .message("Certificates retrieved successfully.")
                .data(certificates)
                .build());
    }
}
