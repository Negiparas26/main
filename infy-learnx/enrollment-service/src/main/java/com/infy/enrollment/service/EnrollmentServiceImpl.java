package com.infy.enrollment.service;

import com.infy.enrollment.dto.*;
import com.infy.enrollment.entity.Enrollment;
import com.infy.enrollment.entity.EnrollmentStatus;
import com.infy.enrollment.exception.CourseNotApprovedException;
import com.infy.enrollment.exception.DuplicateEnrollmentException;
import com.infy.enrollment.exception.LearnerNotVerifiedException;
import com.infy.enrollment.exception.ServiceUnavailableException;
import com.infy.enrollment.repository.EnrollmentRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final RestTemplate restTemplate;

    @Override
    public EnrollmentResponseDTO createEnrollment(EnrollmentRequestDTO request) {
        // 1. Check eligibility via user-service
        checkUserEligibility(request.getUserId());

        // 2. Check course approval via course-service
        checkCourseApproval(request.getCourseId());

        // 3. Check duplicate enrollment
        Optional<Enrollment> existing = enrollmentRepository.findByUserIdAndCourseId(request.getUserId(), request.getCourseId());
        if (existing.isPresent()) {
            throw new DuplicateEnrollmentException("Learner is already enrolled in this course.");
        }

        // 4. Save enrollment
        Enrollment enrollment = Enrollment.builder()
                .userId(request.getUserId())
                .courseId(request.getCourseId())
                .enrollmentDate(LocalDate.now())
                .enrollmentStatus(EnrollmentStatus.ACTIVE)
                .build();

        Enrollment saved = enrollmentRepository.save(enrollment);
        return mapToDTO(saved);
    }

    @Override
    public DuplicateCheckResponseDTO checkDuplicateEnrollment(Long userId, Long courseId) {
        Optional<Enrollment> existing = enrollmentRepository.findByUserIdAndCourseId(userId, courseId);
        if (existing.isPresent()) {
            return DuplicateCheckResponseDTO.builder()
                    .enrolled(true)
                    .enrollmentId(existing.get().getEnrollmentId())
                    .status(existing.get().getEnrollmentStatus().name())
                    .build();
        } else {
            return DuplicateCheckResponseDTO.builder()
                    .enrolled(false)
                    .enrollmentId(null)
                    .status("NOT_ENROLLED")
                    .build();
        }
    }

    @Override
    public InstructorSummaryResponseDTO getInstructorSummary(Long instructorId) {
        // For MVP demo, query courses owned by instructor or query all enrollments
        List<Enrollment> allEnrollments = enrollmentRepository.findAll();
        long total = allEnrollments.size();
        long completed = enrollmentRepository.countByCourseIdInAndEnrollmentStatus(
                allEnrollments.stream().map(Enrollment::getCourseId).toList(), EnrollmentStatus.COMPLETED);
        long inProgress = total - completed;

        return InstructorSummaryResponseDTO.builder()
                .instructorId(instructorId)
                .totalEnrollments(total)
                .completedLearners(completed)
                .learnersInProgress(inProgress)
                .build();
    }

    @CircuitBreaker(name = "userService", fallbackMethod = "userEligibilityFallback")
    public void checkUserEligibility(Long userId) {
        try {
            ResponseEntity<Map> response = restTemplate.getForEntity("http://user-service/users/" + userId + "/eligibility", Map.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Map body = response.getBody();
                Boolean success = (Boolean) body.get("success");
                if (Boolean.FALSE.equals(success)) {
                    throw new LearnerNotVerifiedException("Learner account is not active or verified.");
                }
            }
        } catch (LearnerNotVerifiedException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Unable to verify learner information. Please try again later.");
        }
    }

    public void userEligibilityFallback(Long userId, Throwable t) {
        throw new ServiceUnavailableException("Unable to verify learner information. Please try again later.");
    }

    @CircuitBreaker(name = "courseService", fallbackMethod = "courseDetailsFallback")
    public void checkCourseApproval(Long courseId) {
        try {
            ResponseEntity<Map> response = restTemplate.getForEntity("http://course-service/courses/" + courseId, Map.class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Map body = response.getBody();
                Map data = (Map) body.get("data");
                if (data != null) {
                    String status = (String) data.get("approvalStatus");
                    if (!"APPROVED".equalsIgnoreCase(status) && !"LIVE".equalsIgnoreCase(status)) {
                        throw new CourseNotApprovedException("Course is not available for enrollment.");
                    }
                }
            }
        } catch (CourseNotApprovedException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Course information is currently unavailable.");
        }
    }

    public void courseDetailsFallback(Long courseId, Throwable t) {
        throw new ServiceUnavailableException("Course information is currently unavailable.");
    }

    private EnrollmentResponseDTO mapToDTO(Enrollment enrollment) {
        return EnrollmentResponseDTO.builder()
                .enrollmentId(enrollment.getEnrollmentId())
                .userId(enrollment.getUserId())
                .courseId(enrollment.getCourseId())
                .enrollmentDate(enrollment.getEnrollmentDate())
                .enrollmentStatus(enrollment.getEnrollmentStatus())
                .build();
    }
}
