# Clarification Document

## Purpose

This document identifies missing or unclear requirements from the business requirement and provides simple MVP (Minimum Viable Product) decisions suitable for a training/demo project.

---

## 1. User Roles and Access

**Clarification Question:**

What actions are allowed for each user role?

**MVP Decision:**

- **Learner:** Discover courses, enroll, access content, track progress, complete assessments, and view certifications.
- **Instructor:** Create/manage courses and view enrollment and performance summaries for their own courses.
- **Administrator:** Approve or reject courses before they become available.

---

## 2. Learner Eligibility and Account Verification

**Clarification Question:**

What qualifies a learner as eligible for course enrollment?

**MVP Decision:**

Only learners whose account status is **ACTIVE** are allowed to enroll.

---

## 3. Course Approval Workflow

**Clarification Question:**

What is the lifecycle of a course?

**MVP Decision:**

Course states:

- Draft
- Pending Approval
- Approved
- Rejected
- Live

Only approved courses become live and visible to learners.

---

## 4. Duplicate Enrollment

**Clarification Question:**

Can a learner enroll in the same course more than once?

**MVP Decision:**

No. A learner can have only one enrollment per course.

---

## 5. Progress Tracking

**Clarification Question:**

How should learner progress be measured?

**MVP Decision:**

Track progress as an overall completion percentage (0-100%).

---

## 6. Assessment and Certification

**Clarification Question:**

When should a learner receive a certification?

**MVP Decision:**

A certification is issued only after:

- Course progress reaches 100%.
- Assessment is successfully passed.

---

## 7. Instructor Enrollment Summary

**Clarification Question:**

What information should instructors see?

**MVP Decision:**

Display:

- Total enrollments
- Number of completed learners
- Number of learners in progress

---

## 8. Instructor Performance Summary

**Clarification Question:**

What learner performance information is required?

**MVP Decision:**

Display:

- Assessment score
- Pass/Fail status
- Course completion percentage

---

## 9. Microservice Boundaries

**Clarification Question:**

What is the responsibility of each microservice?

**MVP Decision:**

- **user-service:** User information
- **course-service:** Course management
- **enrollment-service:** Enrollments
- **progress-service:** Progress tracking
- **assessment-service:** Assessments
- **certification-service:** Certifications
- **api-gateway:** Single entry point

---

## 10. Data Ownership

**Clarification Question:**

Which service owns which data?

**MVP Decision:**

Each microservice owns and manages its own database.

---

## 11. Inter-Service Communication

**Clarification Question:**

How should services communicate?

**MVP Decision:**

Services communicate using REST APIs.

---

## 12. API Gateway

**Clarification Question:**

Should clients access services directly?

**MVP Decision:**

No. All client requests go through the API Gateway.

---

## 13. Service Discovery

**Clarification Question:**

How do services locate each other?

**MVP Decision:**

All services register with Spring Cloud Consul and discover each other using Consul.

---

## 14. Centralized Configuration

**Clarification Question:**

Where are common configurations stored?

**MVP Decision:**

Shared configuration is stored and managed using Spring Cloud Consul.

---

## 15. Load Balancing

**Clarification Question:**

How are requests distributed among service instances?

**MVP Decision:**

Spring Cloud Load Balancer distributes requests across available service instances.

---

## 16. Circuit Breaker

**Clarification Question:**

What happens when a service is unavailable?

**MVP Decision:**

Use Resilience4j Circuit Breaker with a simple fallback response indicating the service is temporarily unavailable.

---

## 17. Data Persistence

**Clarification Question:**

How should data be stored?

**MVP Decision:**

Each microservice stores its own data in its own database with sample records for demonstration.

---

## 18. Error Handling

**Clarification Question:**

How should errors be returned?

**MVP Decision:**

Return clear and consistent JSON error responses with appropriate HTTP status codes and messages.

---

## 19. Test Assumptions

**Clarification Question:**

What testing assumptions should be made?

**MVP Decision:**

Assume:

- Sample data is available.
- Services are registered successfully.
- Configuration is loaded from Consul.
- Gateway routes requests correctly.
- Circuit breaker fallback works when a service is unavailable.
- Business rules such as active account verification and duplicate enrollment prevention are validated.

---

## Summary

The above MVP decisions provide clear assumptions for implementing the Learning Management System while keeping the solution simple and suitable for a training/demo project.

---

**End of clarification-document.md**
