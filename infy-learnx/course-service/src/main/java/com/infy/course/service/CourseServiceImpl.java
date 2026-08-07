package com.infy.course.service;

import com.infy.course.dto.CourseApprovalRequestDTO;
import com.infy.course.dto.CourseModuleDTO;
import com.infy.course.dto.CourseResponseDTO;
import com.infy.course.dto.LessonDTO;
import com.infy.course.entity.Course;
import com.infy.course.entity.CourseApprovalStatusEnum;
import com.infy.course.exception.CourseNotFoundException;
import com.infy.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public List<CourseResponseDTO> getAllCourses(CourseApprovalStatusEnum status) {
        List<Course> courses;
        if (status != null) {
            courses = courseRepository.findByApprovalStatus(status);
        } else {
            courses = courseRepository.findAll();
        }
        return courses.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public CourseResponseDTO getCourseById(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with ID: " + courseId));
        return mapToDTO(course);
    }

    @Override
    public CourseResponseDTO approveOrRejectCourse(Long courseId, CourseApprovalRequestDTO request) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with ID: " + courseId));

        course.setApprovalStatus(request.getApprovalStatus());
        if (request.getRemarks() != null) {
            course.setRemarks(request.getRemarks());
        }

        Course saved = courseRepository.save(course);
        return mapToDTO(saved);
    }

    private CourseResponseDTO mapToDTO(Course course) {
        List<CourseModuleDTO> moduleDTOs = course.getModules().stream().map(m ->
                CourseModuleDTO.builder()
                        .moduleId(m.getModuleId())
                        .moduleName(m.getModuleName())
                        .sequenceNumber(m.getSequenceNumber())
                        .lessons(m.getLessons().stream().map(l ->
                                LessonDTO.builder()
                                        .lessonId(l.getLessonId())
                                        .lessonTitle(l.getLessonTitle())
                                        .contentReference(l.getContentReference())
                                        .build()
                        ).collect(Collectors.toList()))
                        .build()
        ).collect(Collectors.toList());

        return CourseResponseDTO.builder()
                .courseId(course.getCourseId())
                .title(course.getTitle())
                .description(course.getDescription())
                .instructorId(course.getInstructorId())
                .approvalStatus(course.getApprovalStatus())
                .remarks(course.getRemarks())
                .createdDate(course.getCreatedDate())
                .modules(moduleDTOs)
                .build();
    }
}
