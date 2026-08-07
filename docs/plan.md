# Plan Document

## Infy_LearnX Technical Implementation Plan

---

## 1. Project Overview

### Project Name

Infy_LearnX Microservices-Based Learning Management System

### Objective

Develop a Spring Boot microservices-based platform that allows learners to:

- Discover courses
- Enroll in approved courses
- Track learning progress
- Attempt assessments
- Earn certificates upon successful completion

The platform must also support:

- Instructor enrollment and performance summaries
- Administrator course approval workflow
- Service discovery using Spring Cloud Consul
- Centralized configuration using Spring Cloud Consul
- API Gateway using Spring Cloud Gateway
- Client-side load balancing using Spring Cloud LoadBalancer
- Fault tolerance using Resilience4j Circuit Breaker

The implementation must follow the engineering standards defined in the project specification.

---

## 2. Functional Requirement Summary

| FR ID | Requirement |
|---|---|
| FR-001 | Browse course catalog |
| FR-002 | View course details |
| FR-003 | Enroll learner in course |
| FR-004 | Prevent duplicate enrollment |
| FR-005 | Track learner progress |
| FR-006 | Attempt assessment |
| FR-007 | Generate certificate |
| FR-008 | View instructor summaries |
| FR-009 | Approve or reject course |
| FR-010 | Route requests through API Gateway |
| FR-011 | Discover services using Consul |
| FR-012 | Apply Load Balancing |
| FR-013 | Circuit Breaker fallback |
| FR-014 | Centralized configuration |

---

## 3. Microservices Architecture Overview

### Services

#### api-gateway

Acts as the single external entry point for all client requests.

#### user-service

Responsible for:

- Learner information
- Instructor information
- Administrator information
- Account status management

#### course-service

Responsible for:

- Course catalog
- Course information
- Course approval workflow
- Course publication status

#### enrollment-service

Responsible for:

- Course enrollment
- Enrollment validation
- Duplicate enrollment prevention

#### progress-service

Responsible for:

- Learner progress tracking
- Course completion percentage

#### assessment-service

Responsible for:

- Assessment management
- Scoring
- Pass/fail determination

#### certification-service

Responsible for:

- Certification eligibility
- Certificate issuance

#### Consul

Responsible for:

- Service discovery
- Centralized configuration

### Architecture Principles

- Every service owns its own database.
- Services communicate through APIs.
- No direct database sharing.
- API Gateway is the only external entry point.
- Consul manages discovery and configuration.
- LoadBalancer resolves service instances.
- Resilience4j protects inter-service communication.

---

## 4. Service Responsibility Matrix

### api-gateway

**Responsibility**

- External entry point
- Request routing

**Owned Data**

- None

**High-Level APIs**

- Route requests to downstream services

**Dependent Services**

- All business services

**Configuration Needs**

- Route definitions
- Gateway configuration

**Resilience Needs**

- Gateway error handling

### user-service

**Responsibility**

- User management
- Account status validation

**Owned Data**

- Learners
- Instructors
- Administrators
- Account status

**High-Level APIs**

- User lookup
- Account status validation

**Dependent Services**

- None

**Configuration Needs**

- Database
- Consul registration

**Resilience Needs**

- Minimal

### course-service

**Responsibility**

- Course catalog
- Approval workflow

**Owned Data**

- Courses
- Approval status

**High-Level APIs**

- Course search
- Course details
- Course approval

**Dependent Services**

- None

**Configuration Needs**

- Database
- Consul registration

**Resilience Needs**

- Minimal

### enrollment-service

**Responsibility**

- Enrollment processing
- Duplicate enrollment validation

**Owned Data**

- Enrollment records

**High-Level APIs**

- Create enrollment
- View enrollments

**Dependent Services**

- user-service
- course-service

**Configuration Needs**

- Database
- Client configuration

**Resilience Needs**

- Circuit Breaker
- Fallback handling

### progress-service

**Responsibility**

- Learner progress tracking
- Completion percentage calculation

**Owned Data**

- Progress records
- Module completion status

**High-Level APIs**

- Update progress
- Retrieve progress

**Dependent Services**

- enrollment-service

**Configuration Needs**

- Database
- Client configuration

**Resilience Needs**

- Circuit Breaker
- Fallback handling

### assessment-service

**Responsibility**

- Assessment attempts
- Question and scoring evaluation

**Owned Data**

- Assessments
- Questions
- Attempts

**High-Level APIs**

- Submit attempt
- Retrieve scores

**Dependent Services**

- enrollment-service
- progress-service

**Configuration Needs**

- Database
- Client configuration

**Resilience Needs**

- Circuit Breaker
- Fallback handling

### certification-service

**Responsibility**

- Certificate issuance
- Verification of eligibility

**Owned Data**

- Certificate records

**High-Level APIs**

- Generate certificate
- Retrieve certificates

**Dependent Services**

- progress-service
- assessment-service

**Configuration Needs**

- Database
- Client configuration

**Resilience Needs**

- Circuit Breaker
- Fallback handling

---

**End of plan.md**
