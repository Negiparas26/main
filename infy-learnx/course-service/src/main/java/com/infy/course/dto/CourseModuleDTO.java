package com.infy.course.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseModuleDTO {
    private Long moduleId;
    private String moduleName;
    private Integer sequenceNumber;
    private List<LessonDTO> lessons;
}
