package com.infy.assessment.config;

import com.infy.assessment.entity.Assessment;
import com.infy.assessment.entity.AssessmentAttempt;
import com.infy.assessment.entity.AssessmentAttemptStatus;
import com.infy.assessment.entity.Question;
import com.infy.assessment.repository.AssessmentAttemptRepository;
import com.infy.assessment.repository.AssessmentRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

	@Autowired
    private AssessmentRepository assessmentRepository;
    private  AssessmentAttemptRepository attemptRepository;
    
    

    @Override
    public void run(String... args) {
        Assessment assessment3001 = Assessment.builder()
                .assessmentId(3001L)
                .courseId(501L)
                .title("Final Assessment")
                .passingScore(70)
                .build();

        Question question4001 = Question.builder()
                .questionId(4001L)
                .assessment(assessment3001)
                .questionText("Explain REST API")
                .marks(5)
                .build();
        
        assessment3001.getQuestions().add(question4001);

        assessmentRepository.save(assessment3001);

        attemptRepository.save(AssessmentAttempt.builder()
                .attemptId(6001L)
                .userId(101L)
                .assessmentId(3001L)
                .courseId(501L)
                .score(85)
                .attemptStatus(AssessmentAttemptStatus.PASSED)
                .attemptTime(LocalDateTime.now())
                .build());
    }
}
