package com.infy.course.dto;

import com.infy.course.entity.CourseApprovalStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDTO {
    private Long courseId;
    private String title;
    private String description;
    private Long instructorId;
    private CourseApprovalStatusEnum approvalStatus;
    private String remarks;
    private LocalDate createdDate;
    private List<CourseModuleDTO> modules;
}
