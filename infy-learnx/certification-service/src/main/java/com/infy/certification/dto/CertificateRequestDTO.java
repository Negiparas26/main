package com.infy.certification.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateRequestDTO {
    @NotNull(message = "userId is mandatory")
    private Long userId;

    @NotNull(message = "courseId is mandatory")
    private Long courseId;
}
