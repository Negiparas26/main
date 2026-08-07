package com.infy.progress.dto;

import com.infy.progress.entity.ProgressStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProgressResponseDTO {
    private Long progressId;
    private Long enrollmentId;
    private Long userId;
    private Long courseId;
    private Integer completionPercentage;
    private ProgressStatus progressStatus;
}
