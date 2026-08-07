package com.infy.course.dto;

import com.infy.course.entity.CourseApprovalStatusEnum;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseApprovalRequestDTO {
    @NotNull(message = "Approval status is mandatory")
    private CourseApprovalStatusEnum approvalStatus;
    private String remarks;
}
