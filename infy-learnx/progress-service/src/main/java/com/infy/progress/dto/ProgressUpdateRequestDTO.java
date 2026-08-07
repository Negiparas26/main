package com.infy.progress.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProgressUpdateRequestDTO {
    @NotNull(message = "enrollmentId is mandatory")
    private Long enrollmentId;

    @NotNull(message = "moduleId is mandatory")
    private Long moduleId;

    @NotNull(message = "completionPercentage is mandatory")
    @Min(value = 0, message = "Completion percentage cannot be less than 0")
    @Max(value = 100, message = "Completion percentage cannot be greater than 100")
    private Integer completionPercentage;
}
