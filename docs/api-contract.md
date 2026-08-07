# API Contract Document

## Infy_LearnX Microservices Platform

---

## 1. API Overview

The Infy LearnX platform follows a microservices architecture where all client requests are routed through an API Gateway.

### External API Access

- All external APIs are accessed through **api-gateway**.
- External clients must not access internal microservices directly.
- The API Gateway acts as the single entry point for all client requests.
- The gateway forwards requests to the appropriate downstream microservice.

### Internal API Access

- Each microservice exposes internal REST APIs.
- These APIs are intended for service-to-service communication.
- External applications should always use the gateway routes instead of calling services directly.

### Service-to-Service Communication

- Services communicate using registered service names.
- Spring Cloud Consul provides service discovery.
- Spring Cloud Load Balancer resolves service instances.
- No hardcoded host names or port numbers should be used.

**Example Flow:**

```
Client
  |
  v
API Gateway
  |
  +--> Course Service
  +--> Enrollment Service
  +--> User Service
```

---

## 2. Authentication Assumptions

The MVP keeps authentication simple.

**Assumptions:**

- User identity is available before invoking protected APIs.
- Role validation is handled at the business layer.
- Complex authentication mechanisms such as OAuth or JWT are outside the MVP scope.
- Services validate user role where required.

**Supported roles:**

- Learner
- Instructor
- Admin

---

## 3. Gateway Route Catalog

All external requests must pass through **api-gateway**.

| HTTP Method | Gateway Endpoint | Target Service | Purpose |
|---|---|---|---|
| GET | /api/courses | course-service | Browse course catalog |
| GET | /api/courses/{courseId} | course-service | View course details |
| POST | /api/enrollments | enrollment-service | Enroll learner in course |
| GET | /api/progress/{userId}/{courseId} | progress-service | View learner progress |
| POST | /api/assessments/{assessmentId}/attempts | assessment-service | Submit assessment attempt |
| GET | /api/certificates/{userId} | certification-service | View learner certificates |
| GET | /api/instructors/{instructorId}/courses/summary | enrollment-service | View instructor summary |
| POST | /api/courses/{courseId}/approval | course-service | Approve or reject course |

### Gateway Responsibilities

The gateway **should**:

- Accept client requests.
- Route requests to the appropriate microservice.
- Hide internal service URLs.
- Forward requests using service names registered in Consul.
- Return responses received from downstream services.

The gateway should **not**:

- Contain business logic.
- Access databases.
- Perform business validations.
- Store application data.

---

## 4. Service-wise Endpoint Catalog

### A. user-service

#### Purpose

Manages learner, instructor, and administrator information.

#### Endpoint: Get User Details

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /users/{userId} |
| Purpose | Retrieve user information |

**Path Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| userId | Long | Yes | Unique user identifier |

#### Endpoint: Check Learner Eligibility

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /users/{userId}/eligibility |
| Purpose | Verify whether learner is eligible for course enrollment |

**Business Rules**

- User must exist.
- User role must be LEARNER.
- User status must be ACTIVE or VERIFIED.

---

### B. course-service

#### Purpose

Manages courses, modules, lessons, and course approval.

#### Endpoint: Get Course Catalog

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /courses |
| Purpose | Retrieve available courses |

**Optional Query Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| page | Integer | No | Page number |
| size | Integer | No | Number of records |
| status | String | No | Approval status filter |

#### Endpoint: Get Course Details

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /courses/{courseId} |
| Purpose | Retrieve complete course information |

**Path Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| courseId | Long | Yes | Unique course identifier |

#### Endpoint: Approve or Reject Course

| Item | Value |
|---|---|
| HTTP Method | POST |
| Endpoint | /courses/{courseId}/approval |
| Purpose | Update course approval status |

**Path Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| courseId | Long | Yes | Course identifier |

**Request Fields**

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| approvalStatus | String | Yes | APPROVED or REJECTED | Course approval status |
| remarks | String | No | Optional | Admin comments |

**Business Rules**

- Course must exist.
- Only Admin can approve or reject courses.
- Only APPROVED / LIVE courses are available for learner enrollment.

---

### C. enrollment-service

#### Purpose

Handles learner enrollment and duplicate enrollment validation.

#### Endpoint: Create Enrollment

| Item | Value |
|---|---|
| HTTP Method | POST |
| Endpoint | /enrollments |
| Purpose | Enroll learner into a course |

**Request Fields**

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| userId | Long | Yes | Must exist | Learner identifier |
| courseId | Long | Yes | Must exist | Course identifier |

**Business Rules**

- Learner must exist.
- Learner must have ACTIVE or VERIFIED status.
- Course must exist.
- Course must be APPROVED or LIVE.
- Duplicate enrollment is not allowed.

#### Endpoint: Check Duplicate Enrollment

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /enrollments/check |
| Purpose | Verify whether learner is already enrolled |

**Query Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| userId | Long | Yes | Learner identifier |
| courseId | Long | Yes | Course identifier |

**Response**

Returns:

- Enrollment exists
- Enrollment not found

---

### D. progress-service

#### Purpose

Tracks learner progress for enrolled courses.

#### Endpoint: Update Learner Progress

| Item | Value |
|---|---|
| HTTP Method | PUT |
| Endpoint | /progress |
| Purpose | Update learner course progress |

**Request Fields**

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| enrollmentId | Long | Yes | Must exist | Enrollment identifier |
| moduleId | Long | Yes | Must exist | Module identifier |
| completionPercentage | Integer | Yes | 0-100 | Progress percentage |

**Business Rules**

- Learner must be enrolled.
- Completion percentage must be between 0 and 100.
- Progress cannot be updated for a non-enrolled learner.

#### Endpoint: Get Learner Progress

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /progress/{userId}/{courseId} |
| Purpose | Retrieve learner progress |

**Path Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| userId | Long | Yes | Learner identifier |
| courseId | Long | Yes | Course identifier |

---

### E. assessment-service

#### Purpose

Manages assessments, questions, learner attempts, and scoring.

#### Endpoint: Submit Assessment Attempt

| Item | Value |
|---|---|
| HTTP Method | POST |
| Endpoint | /assessments/{assessmentId}/attempts |
| Purpose | Submit learner assessment |

**Path Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| assessmentId | Long | Yes | Assessment identifier |

**Request Fields**

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| userId | Long | Yes | Must exist | Learner identifier |
| courseId | Long | Yes | Must exist | Course identifier |
| answers | List | Yes | Cannot be empty | Learner answers |

**Business Rules**

- Learner must be enrolled.
- Progress threshold must be achieved.
- Assessment must exist.

#### Endpoint: Get Assessment Score

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /assessments/{assessmentId}/score/{userId} |
| Purpose | Retrieve learner assessment score |

---

### F. certification-service

#### Purpose

Issues certificates for eligible learners.

#### Endpoint: Issue Certificate

| Item | Value |
|---|---|
| HTTP Method | POST |
| Endpoint | /certificates |
| Purpose | Generate learner certificate |

**Request Fields**

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| userId | Long | Yes | Must exist | Learner identifier |
| courseId | Long | Yes | Must exist | Course identifier |

**Business Rules**

- Course must be completed.
- Assessment must be passed.
- Duplicate certificates are not allowed.

#### Endpoint: Get Certificates

| Item | Value |
|---|---|
| HTTP Method | GET |
| Endpoint | /certificates/{userId} |
| Purpose | Retrieve learner certificates |

**Path Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| userId | Long | Yes | Learner identifier |

---

## 5. Request Contracts

### Enrollment Request

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| userId | Long | Yes | Must exist | Learner ID |
| courseId | Long | Yes | Must exist | Course ID |

### Progress Update Request

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| enrollmentId | Long | Yes | Must exist | Enrollment ID |
| moduleId | Long | Yes | Must exist | Module ID |
| completionPercentage | Integer | Yes | 0-100 | Progress percentage |

### Assessment Attempt Request

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| userId | Long | Yes | Must exist | Learner ID |
| courseId | Long | Yes | Must exist | Course ID |
| answers | List | Yes | Cannot be empty | Assessment answers |

### Course Approval Request

| Field | Type | Required | Validation | Description |
|---|---|---|---|---|
| approvalStatus | String | Yes | APPROVED or REJECTED | Approval decision |
| remarks | String | No | Optional | Admin remarks |

---

## 6. Response Contracts

### Success Response Structure

| Field | Type | Description |
|---|---|---|
| success | Boolean | Indicates successful operation |
| message | String | Success message |
| data | Object | Returned business data |
| timestamp | DateTime | Response generation time |

**Example**

```json
{
  "success": true,
  "message": "Enrollment completed successfully.",
  "data": {
    "enrollmentId": 9001
  },
  "timestamp": "2026-08-06T10:30:00"
}
```

### Error Response Structure

| Field | Type | Description |
|---|---|---|
| success | Boolean | Always false |
| errorCode | String | Business or technical error code |
| message | String | Error description |
| timestamp | DateTime | Error occurrence time |

**Example**

```json
{
  "success": false,
  "errorCode": "DUPLICATE_ENROLLMENT",
  "message": "Learner is already enrolled in this course.",
  "timestamp": "2026-08-06T10:35:00"
}
```

---

## 7. DTO Definitions (Conceptual)

### Request DTOs

- EnrollmentRequestDTO
- ProgressUpdateRequestDTO
- AssessmentAttemptRequestDTO
- CourseApprovalRequestDTO
- CertificateRequestDTO

### Response DTOs

- CourseResponseDTO
- EnrollmentResponseDTO
- ProgressResponseDTO
- AssessmentResponseDTO
- CertificateResponseDTO
- InstructorSummaryResponseDTO
- ErrorResponseDTO

DTOs are used only for API request and response contracts. Entity classes should not be exposed directly through REST APIs.

---

## 8. Validation Rules

### Request-Level Validations

- Mandatory fields must not be null.
- Numeric IDs must be positive.
- String fields must not be blank.
- Email fields must follow a valid email format where applicable.
- Completion percentage must be between 0 and 100.
- Assessment answers must not be empty.
- Approval status must contain a valid enum value.

### Business-Level Validations

#### Enrollment

- Learner must exist.
- Learner account must be ACTIVE or VERIFIED.
- Course must exist.
- Course must be APPROVED or LIVE.
- Duplicate enrollment is not allowed.

#### Progress

- Learner must have an active enrollment.
- Progress updates are allowed only for enrolled learners.

#### Assessment

- Learner must be enrolled.
- Required progress threshold must be met.
- Assessment must exist.

#### Certification

- Learner must complete the course.
- Learner must pass the assessment.
- Certificate must not already exist.

---

## 9. Error Responses

| HTTP Status | Error Code | Error Message | Scenario | Owning Service |
|---|---|---|---|---|
| 400 | VALIDATION_ERROR | Invalid request data | Request validation failed | All Services |
| 404 | LEARNER_NOT_FOUND | Learner not found | Invalid learner ID | user-service |
| 403 | LEARNER_NOT_VERIFIED | Learner account is not active or verified | Enrollment attempted by inactive learner | user-service |
| 404 | COURSE_NOT_FOUND | Course not found | Invalid course ID | course-service |
| 403 | COURSE_NOT_APPROVED | Course is not available for enrollment | Course not approved / live | course-service |
| 409 | DUPLICATE_ENROLLMENT | Learner already enrolled | Duplicate enrollment request | enrollment-service |
| 403 | PROGRESS_THRESHOLD_NOT_MET | Progress requirement not satisfied | Assessment attempted too early | progress-service |
| 404 | ASSESSMENT_NOT_FOUND | Assessment not found | Invalid assessment | assessment-service |
| 403 | CERTIFICATE_NOT_ELIGIBLE | Learner is not eligible for certificate | Completion criteria not met | certification-service |
| 503 | SERVICE_UNAVAILABLE | Requested service is temporarily unavailable | Downstream service failure | All Services |
| 502 | GATEWAY_ROUTE_ERROR | Unable to route request | Gateway routing failure | api-gateway |

---

## 10. Pagination and Filtering

The following APIs may support pagination and filtering.

### Course Catalog

Optional Parameters:

- page
- size
- sort
- status
- instructorId

### Instructor Summary

Optional Parameters:

- page
- size
- courseId
- learnerStatus

### Certificate List

Optional Parameters:

- page
- size

---

## 11. Inter-Service API Calls

### enrollment-service

Calls:

- **user-service**
  - Validate learner existence.
  - Validate learner eligibility.
- **course-service**
  - Validate course availability.
  - Validate course approval status.

### progress-service

Calls:

- **enrollment-service**
  - Validate active enrollment.

### assessment-service

Calls:

- **enrollment-service**
  - Verify learner enrollment.
- **progress-service**
  - Verify learner has reached the required progress threshold.

### certification-service

Calls:

- **progress-service**
  - Verify course completion.
- **assessment-service**
  - Verify learner passed the assessment.

---

## 12. Load Balancing Assumption

- All service-to-service communication uses logical service names.
- Service instances are discovered using Spring Cloud Consul.
- Spring Cloud Load Balancer distributes requests across available service instances.
- Hardcoded hostnames and port numbers should not be used.

**Example:**

```
http://user-service
http://course-service
http://enrollment-service
```

---

## 13. Resilience and Fallback API Behavior

| Downstream Service | Fallback Behavior |
|---|---|
| user-service | Return "Unable to verify learner information. Please try again later." |
| course-service | Return "Course information is currently unavailable." |
| enrollment-service | Return "Enrollment service is temporarily unavailable." |
| progress-service | Return "Unable to retrieve learner progress." |
| assessment-service | Return "Assessment service is currently unavailable." |
| certification-service | Return "Certificate service is temporarily unavailable." |

**General Rules:**

- Circuit Breaker protects all inter-service calls.
- Fallback responses must be user-friendly.
- HTTP 503 (Service Unavailable) should be returned where appropriate.
- Errors should be logged for troubleshooting.

---

## 14. Requirement Mapping

| FR ID | Endpoint | Acceptance Criteria |
|---|---|---|
| FR-001 | GET /api/courses | AC-001 |
| FR-002 | GET /api/courses/{courseId} | AC-002 |
| FR-003 | POST /api/enrollments | AC-003 |
| FR-004 | GET /enrollments/check | AC-004 |
| FR-005 | GET /api/progress/{userId}/{courseId} | AC-005 |
| FR-006 | POST /api/assessments/{assessmentId}/attempts | AC-006 |
| FR-007 | POST /certificates | AC-007 |
| FR-008 | GET /api/instructors/{instructorId}/courses/summary | AC-008 |
| FR-009 | POST /api/courses/{courseId}/approval | AC-009 |
| FR-010 | API Gateway Routes | AC-010 |
| FR-011 | Consul Service Discovery | AC-011 |
| FR-012 | Load Balanced Calls | AC-012 |
| FR-013 | Circuit Breaker Fallback | AC-013 |
| FR-014 | Centralized Configuration | AC-014 |

---

## 15. Sample Requests and Responses

### Positive Example: Course Enrollment

**Request**

```json
POST /api/enrollments

{
  "userId": 101,
  "courseId": 501
}
```

**Response**

```json
{
  "success": true,
  "message": "Enrollment completed successfully.",
  "data": {
    "enrollmentId": 9001
  }
}
```

### Negative Example: Duplicate Enrollment

**Request**

```json
POST /api/enrollments

{
  "userId": 101,
  "courseId": 501
}
```

**Response**

```json
{
  "success": false,
  "errorCode": "DUPLICATE_ENROLLMENT",
  "message": "Learner is already enrolled in this course."
}
```

### Negative Example: Course Not Approved

**Response**

```json
{
  "success": false,
  "errorCode": "COURSE_NOT_APPROVED",
  "message": "Course is not available for enrollment."
}
```

### Negative Example: Service Unavailable

**Response**

```json
{
  "success": false,
  "errorCode": "SERVICE_UNAVAILABLE",
  "message": "The requested service is temporarily unavailable. Please try again later."
}
```

---

**End of api-contract.md**
