package com.infy.course.config;

import com.infy.course.entity.Course;
import com.infy.course.entity.CourseApprovalStatusEnum;
import com.infy.course.entity.CourseModule;
import com.infy.course.entity.Lesson;
import com.infy.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CourseRepository courseRepository;

    @Override
    public void run(String... args) {
        Course course501 = Course.builder()
                .courseId(501L)
                .title("Spring Boot Microservices")
                .description("Learn Spring Cloud Microservices Architecture")
                .instructorId(201L)
                .approvalStatus(CourseApprovalStatusEnum.LIVE)
                .createdDate(LocalDate.of(2026, 1, 10))
                .build();

        CourseModule module1001 = CourseModule.builder()
                .moduleId(1001L)
                .course(course501)
                .moduleName("Spring Basics")
                .sequenceNumber(1)
                .build();

        Lesson lesson5001 = Lesson.builder()
                .lessonId(5001L)
                .module(module1001)
                .lessonTitle("Introduction to Spring Boot")
                .contentReference("video-001")
                .build();
        module1001.getLessons().add(lesson5001);

        CourseModule module1002 = CourseModule.builder()
                .moduleId(1002L)
                .course(course501)
                .moduleName("Microservices")
                .sequenceNumber(2)
                .build();

        Lesson lesson5002 = Lesson.builder()
                .lessonId(5002L)
                .module(module1002)
                .lessonTitle("Spring Cloud Gateway")
                .contentReference("video-002")
                .build();
        module1002.getLessons().add(lesson5002);

        course501.getModules().add(module1001);
        course501.getModules().add(module1002);
        courseRepository.save(course501);

        Course course502 = Course.builder()
                .courseId(502L)
                .title("AWS Fundamentals")
                .description("Cloud computing basics with AWS")
                .instructorId(201L)
                .approvalStatus(CourseApprovalStatusEnum.APPROVED)
                .createdDate(LocalDate.of(2026, 1, 15))
                .build();
        courseRepository.save(course502);

        Course course503 = Course.builder()
                .courseId(503L)
                .title("Docker Essentials")
                .description("Containerization for modern applications")
                .instructorId(201L)
                .approvalStatus(CourseApprovalStatusEnum.PENDING)
                .createdDate(LocalDate.of(2026, 1, 20))
                .build();
        courseRepository.save(course503);
    }
}
