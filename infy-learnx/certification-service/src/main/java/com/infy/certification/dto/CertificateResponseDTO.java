package com.infy.certification.dto;

import com.infy.certification.entity.CertificateStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateResponseDTO {
    private Long certificateId;
    private Long userId;
    private Long courseId;
    private LocalDate issueDate;
    private CertificateStatus certificateStatus;
}
