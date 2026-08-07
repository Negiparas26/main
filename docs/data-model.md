# Data Model Document

## Infy_LearnX Microservices Platform

---

## 1. Data Ownership Overview

Infy_LearnX follows a microservices architecture where each microservice owns and manages its own database. Data is isolated between services to ensure loose coupling and independent deployment.

### Data Ownership Principles

- Every microservice owns its own entities and database.
- No shared database is used.
- Services communicate only through APIs.
- Cross-service relationships are maintained using reference IDs.
- No direct foreign keys exist across service databases.
- Each service manages its own local transactions.

### Service Ownership

| Service | Owned Entities |
|---|---|
| user-service | User, Role |
| course-service | Course, CourseModule, Lesson, CourseApprovalStatus |
| enrollment-service | Enrollment |
| progress-service | LearnerProgress, ModuleCompletion |
| assessment-service | Assessment, Question, AssessmentAttempt |
| certification-service | Certificate |
| api-gateway | No business data |

---

## 2. Service-wise Entities

### A. user-service

#### Entity: User

**Purpose**

Stores learner, instructor, and administrator information.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| userId | Long | Unique user identifier | Yes | Must be unique | 101 |
| firstName | String | First name | Yes | Cannot be empty | John |
| lastName | String | Last name | Yes | Cannot be empty | Smith |
| email | String | Email address | Yes | Valid and unique email | john@test.com |
| roleId | Long | Reference to role | Yes | Must exist | 1 |
| status | UserStatus | Account status | Yes | Valid enum value | ACTIVE |
| createdDate | Date | Account creation date | No | Valid date | 2026-01-01 |

#### Entity: Role

**Purpose**

Defines supported user roles.

Supported Roles:

- LEARNER
- INSTRUCTOR
- ADMIN

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| roleId | Long | Unique role identifier | Yes | Must be unique | 1 |
| roleName | UserRole | User role | Yes | Valid enum value | LEARNER |

---

### B. course-service

#### Entity: Course

**Purpose**

Stores information about available courses.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| courseId | Long | Unique course identifier | Yes | Must be unique | 501 |
| title | String | Course title | Yes | Cannot be empty | Spring Boot Microservices |
| description | String | Course description | No | Maximum length validation | Learn Spring Cloud |
| instructorId | Long | Reference to instructor | Yes | Must exist | 201 |
| approvalStatus | CourseApprovalStatus | Course approval state | Yes | Valid enum value | LIVE |
| createdDate | Date | Course creation date | No | Valid date | 2026-01-10 |

#### Entity: CourseModule

**Purpose**

Represents modules belonging to a course.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| moduleId | Long | Unique module identifier | Yes | Must be unique | 1001 |
| courseId | Long | Reference to course | Yes | Must exist | 501 |
| moduleName | String | Module title | Yes | Cannot be empty | Spring Basics |
| sequenceNumber | Integer | Display order | Yes | Positive value | 1 |

#### Entity: Lesson

**Purpose**

Stores lesson information under each course module.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| lessonId | Long | Unique lesson identifier | Yes | Must be unique | 5001 |
| moduleId | Long | Reference to module | Yes | Must exist | 1001 |
| lessonTitle | String | Lesson title | Yes | Cannot be empty | Introduction to Spring Boot |
| contentReference | String | Content location/reference | Yes | Cannot be empty | video-001 |

#### Entity: CourseApprovalStatus

**Purpose**

Represents the approval workflow state of a course.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| statusId | Long | Unique status identifier | Yes | Must be unique | 1 |
| statusName | CourseApprovalStatus | Approval status | Yes | Valid enum value | APPROVED |

---

### C. enrollment-service

#### Entity: Enrollment

**Purpose**

Stores learner enrollment information.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| enrollmentId | Long | Unique enrollment identifier | Yes | Must be unique | 9001 |
| userId | Long | Reference to learner | Yes | Learner must exist | 101 |
| courseId | Long | Reference to course | Yes | Course must exist | 501 |
| enrollmentDate | Date | Enrollment date | Yes | Valid date | 2026-02-01 |
| enrollmentStatus | EnrollmentStatus | Enrollment status | Yes | Valid enum value | ACTIVE |

---

### D. progress-service

#### Entity: LearnerProgress

**Purpose**

Stores learner progress for an enrolled course.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| progressId | Long | Unique progress identifier | Yes | Must be unique | 7001 |
| enrollmentId | Long | Reference to enrollment | Yes | Enrollment must exist | 9001 |
| userId | Long | Reference to learner | Yes | Valid learner | 101 |
| courseId | Long | Reference to course | Yes | Valid course | 501 |
| completionPercentage | Integer | Progress percentage | Yes | 0-100 | 75 |
| progressStatus | ProgressStatus | Progress state | Yes | Valid enum | IN_PROGRESS |

#### Entity: ModuleCompletion

**Purpose**

Stores completion details for each course module.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| completionId | Long | Unique completion identifier | Yes | Must be unique | 8001 |
| enrollmentId | Long | Reference to enrollment | Yes | Enrollment must exist | 9001 |
| moduleId | Long | Reference to module | Yes | Module must exist | 1001 |
| completed | Boolean | Completion flag | Yes | True/False | true |
| completedDate | Date | Completion date | No | Valid date | 2026-03-01 |

---

### E. assessment-service

#### Entity: Assessment

**Purpose**

Stores course assessment information.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| assessmentId | Long | Unique assessment identifier | Yes | Must be unique | 3001 |
| courseId | Long | Reference to course | Yes | Course must exist | 501 |
| title | String | Assessment title | Yes | Cannot be empty | Final Assessment |
| passingScore | Integer | Minimum passing score | Yes | Positive value | 70 |

#### Entity: Question

**Purpose**

Stores assessment questions.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| questionId | Long | Unique question identifier | Yes | Must be unique | 4001 |
| assessmentId | Long | Reference to assessment | Yes | Assessment must exist | 3001 |
| questionText | String | Question text | Yes | Cannot be empty | Explain REST API |
| marks | Integer | Marks allocated | Yes | Positive value | 5 |

#### Entity: AssessmentAttempt

**Purpose**

Stores learner assessment attempts.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| attemptId | Long | Unique attempt identifier | Yes | Must be unique | 6001 |
| userId | Long | Reference to learner | Yes | Valid learner | 101 |
| assessmentId | Long | Reference to assessment | Yes | Assessment must exist | 3001 |
| courseId | Long | Reference to course | Yes | Course must exist | 501 |
| score | Integer | Obtained score | Yes | Valid score | 85 |
| attemptStatus | AssessmentAttemptStatus | Attempt result | Yes | Valid enum | PASSED |

---

### F. certification-service

#### Entity: Certificate

**Purpose**

Stores learner certificate information.

| Field Name | Data Type | Description | Required | Validation Rule | Example |
|---|---|---|---|---|---|
| certificateId | Long | Unique certificate identifier | Yes | Must be unique | 10001 |
| userId | Long | Reference to learner | Yes | Learner must exist | 101 |
| courseId | Long | Reference to course | Yes | Course must exist | 501 |
| issueDate | Date | Certificate issue date | Yes | Valid date | 2026-04-01 |
| certificateStatus | CertificateStatus | Certificate status | Yes | Valid enum | ISSUED |

---

## 4. Relationships

### User and Enrollment

- One learner can enroll in multiple courses.
- Enrollment stores **userId** as a logical reference.
- No foreign key exists between user-service and enrollment-service.

### Course and Enrollment

- One course can have multiple learners.
- Enrollment stores **courseId** as a logical reference.
- No foreign key exists between course-service and enrollment-service.

### Enrollment and Progress

- One enrollment has one learner progress record.
- One enrollment can have multiple module completion records.
- Progress stores **enrollmentId** as a logical reference.

### Assessment and Assessment Attempt

- One assessment can have multiple learner attempts.
- AssessmentAttempt stores **assessmentId** and **userId** as logical references.

### User and Certificate

- One learner can earn multiple certificates.
- Certificate stores **userId** and **courseId** as logical references.
- No foreign key exists between certification-service and user-service.

---

## 5. Keys

### Primary Keys

#### user-service

- userId
- roleId

#### course-service

- courseId
- moduleId
- lessonId
- statusId

#### enrollment-service

- enrollmentId

#### progress-service

- progressId
- completionId

#### assessment-service

- assessmentId
- questionId
- attemptId

#### certification-service

- certificateId

### Unique Constraints

#### user-service

- email

#### enrollment-service

- userId + courseId

Purpose: Prevents duplicate enrollment.

#### certification-service

- userId + courseId

Purpose: Ensures only one certificate is issued per learner for a course.

### Logical Reference Keys

The following IDs are stored only as references:

- userId
- courseId
- enrollmentId
- moduleId
- assessmentId

These are validated through service APIs and **do not create foreign key relationships** across databases.

---

## 6. Constraints

### user-service Constraints

- Email must be unique.
- User role is mandatory.
- User status is mandatory.
- Only learners with VERIFIED or ACTIVE status can enroll in courses.
- Role must be one of:
  - LEARNER
  - INSTRUCTOR
  - ADMIN

### course-service Constraints

- Course title is mandatory.
- Every course must have an instructor.
- Course approval status is mandatory.
- Only APPROVED / LIVE courses are available for enrollment.
- Every module must belong to a valid course.
- Every lesson must belong to a valid module.

### enrollment-service Constraints

- userId is mandatory.
- courseId is mandatory.
- Enrollment date is mandatory.
- Duplicate enrollment is not allowed.

Unique Constraint: userId + courseId

Purpose: Prevents duplicate enrollment.

### progress-service Constraints

- Progress must belong to an existing enrollment.
- Completion percentage must be between 0 and 100.
- Module completion must belong to the learner's enrolled course.
- Progress cannot be updated for learners who are not enrolled.

### assessment-service Constraints

- Assessment must belong to an existing course.
- Questions must belong to a valid assessment.
- Learner must satisfy eligibility rules before attempting an assessment.
- Score must be within the allowed range.

### certification-service Constraints

- Certificate is issued only after successful course completion.
- Assessment pass criteria must be satisfied.
- Only one certificate can exist for a learner and course.

Unique Constraint: userId + courseId

Purpose: Ensures only one certificate is issued per completed course.

---

## 7. Validations

### Entity-Level Validations

#### User

- userId must be unique.
- Email must follow a valid email format.
- First name cannot be empty.
- Last name cannot be empty.
- Role must exist.
- Status must contain a valid enum value.

#### Role

- Role name is mandatory.
- Role must be LEARNER, INSTRUCTOR, or ADMIN.

#### Course

- Course title cannot be empty.
- Instructor reference is mandatory.
- Approval status must contain a valid value.

#### CourseModule

- Module name cannot be empty.
- Course reference is mandatory.

#### Lesson

- Lesson title cannot be empty.
- Module reference is mandatory.

#### Enrollment

- userId is mandatory.
- courseId is mandatory.
- Duplicate enrollment must not exist.

#### LearnerProgress

- enrollmentId is mandatory.
- Completion percentage must be between 0 and 100.

#### ModuleCompletion

- enrollmentId is mandatory.
- moduleId is mandatory.

#### Assessment

- Course reference is mandatory.
- Passing score must be greater than zero.

#### Question

- Question text cannot be empty.
- Marks must be greater than zero.

#### AssessmentAttempt

- Learner reference is mandatory.
- Assessment reference is mandatory.
- Score cannot be negative.

#### Certificate

- userId is mandatory.
- courseId is mandatory.
- Certificate cannot be issued before eligibility is confirmed.

### Business-Level Validations

#### Enrollment Validation

Before enrollment:

1. Verify learner exists.
2. Verify learner account is ACTIVE or VERIFIED.
3. Verify course exists.
4. Verify course is APPROVED or LIVE.
5. Check duplicate enrollment.

#### Progress Validation

Before updating progress:

1. Verify learner is enrolled.
2. Verify enrollment is active.
3. Update learner progress.

#### Assessment Validation

Before assessment attempt:

1. Verify learner enrollment.
2. Verify required progress threshold.
3. Allow assessment attempt.

#### Certification Validation

Before certificate issuance:

1. Verify learner completed the course.
2. Verify learner passed the assessment.
3. Verify certificate does not already exist.
4. Issue certificate.

---

## 8. Enums

### UserStatus

- ACTIVE
- INACTIVE
- VERIFIED
- PENDING

### UserRole

- LEARNER
- INSTRUCTOR
- ADMIN

### CourseApprovalStatus

- DRAFT
- PENDING
- APPROVED
- REJECTED
- LIVE

### EnrollmentStatus

- ACTIVE
- COMPLETED
- CANCELLED

### ProgressStatus

- NOT_STARTED
- IN_PROGRESS
- COMPLETED

### AssessmentAttemptStatus

- STARTED
- PASSED
- FAILED

### CertificateStatus

- PENDING
- ISSUED
- REVOKED

---

## 9. Sample Data

### user-service

#### User

| userId | firstName | lastName | email | role | status |
|---|---|---|---|---|---|
| 101 | John | Smith | john@test.com | LEARNER | ACTIVE |
| 201 | Alice | Brown | alice@test.com | INSTRUCTOR | ACTIVE |
| 301 | Admin | User | admin@test.com | ADMIN | ACTIVE |

#### Role

| roleId | roleName |
|---|---|
| 1 | LEARNER |
| 2 | INSTRUCTOR |
| 3 | ADMIN |

### course-service

#### Course

| courseId | title | instructorId | approvalStatus |
|---|---|---|---|
| 501 | Spring Boot Microservices | 201 | LIVE |
| 502 | AWS Fundamentals | 201 | APPROVED |

#### CourseModule

| moduleId | courseId | moduleName |
|---|---|---|
| 1001 | 501 | Spring Basics |
| 1002 | 501 | Microservices |

#### Lesson

| lessonId | moduleId | lessonTitle |
|---|---|---|
| 5001 | 1001 | Introduction to Spring Boot |
| 5002 | 1002 | Spring Cloud Gateway |

### enrollment-service

#### Enrollment

| enrollmentId | userId | courseId | enrollmentStatus |
|---|---|---|---|
| 9001 | 101 | 501 | ACTIVE |

### progress-service

#### LearnerProgress

| progressId | enrollmentId | completionPercentage | progressStatus |
|---|---|---|---|
| 7001 | 9001 | 75 | IN_PROGRESS |

#### ModuleCompletion

| completionId | enrollmentId | moduleId | completed |
|---|---|---|---|
| 8001 | 9001 | 1001 | true |

### assessment-service

#### Assessment

| assessmentId | courseId | title | passingScore |
|---|---|---|---|
| 3001 | 501 | Final Assessment | 70 |

#### Question

| questionId | assessmentId | questionText | marks |
|---|---|---|---|
| 4001 | 3001 | Explain REST API | 5 |

#### AssessmentAttempt

| attemptId | userId | assessmentId | score | attemptStatus |
|---|---|---|---|---|
| 6001 | 101 | 3001 | 85 | PASSED |

### certification-service

#### Certificate

| certificateId | userId | courseId | certificateStatus |
|---|---|---|---|
| 10001 | 101 | 501 | ISSUED |

---

## 10. Requirement-to-Entity Mapping

The following table maps functional requirements to the responsible microservice and its primary entities.

| Requirement ID | Requirement Description | Service | Entity |
|---|---|---|---|
| FR-001 | Browse/Search Course Catalog | course-service | Course |
| FR-002 | View Course Details | course-service | Course, CourseModule, Lesson |
| FR-003 | Enroll Learner in Course | enrollment-service | Enrollment |
| FR-004 | Prevent Duplicate Enrollment | enrollment-service | Enrollment |
| FR-005 | Track Learner Progress | progress-service | LearnerProgress, ModuleCompletion |
| FR-006 | Attempt Assessment | assessment-service | Assessment, Question, AssessmentAttempt |
| FR-007 | Issue Certificate | certification-service | Certificate |
| FR-008 | View Instructor Enrollment Summary | enrollment-service | Enrollment |
| FR-009 | View Instructor Performance Summary | assessment-service | AssessmentAttempt |
| FR-010 | Approve or Reject Course | course-service | Course, CourseApprovalStatus |
| FR-011 | Service Discovery | All Services | Service Configuration |
| FR-012 | Load Balanced Service Communication | All Services | Service Configuration |
| FR-013 | Circuit Breaker Support | All Services | Service Configuration |
| FR-014 | Centralized Configuration | All Services | Configuration Data |

---

## 11. JPA Mapping Suggestions

The following are recommended JPA relationship suggestions only. No implementation code is generated.

### user-service

Suggested Relationships:

- One Role can be assigned to many Users.
- Each User belongs to one Role.

Suggested Mapping:

```
Role (1) ----- (*) User
```

### course-service

Suggested Relationships:

- One Course can contain many CourseModules.
- One CourseModule can contain many Lessons.

Suggested Mapping:

```
Course (1) ----- (*) CourseModule
CourseModule (1) ----- (*) Lesson
```

### enrollment-service

Suggested Relationships:

- Enrollment is an independent entity.
- userId and courseId should be stored only as reference values.
- Do not create foreign keys to user-service or course-service databases.

### progress-service

Suggested Relationships:

- One LearnerProgress belongs to one Enrollment.
- One LearnerProgress can contain multiple ModuleCompletion records.

Suggested Mapping:

```
LearnerProgress (1) ----- (*) ModuleCompletion
```

### assessment-service

Suggested Relationships:

- One Assessment contains many Questions.
- One Assessment contains many AssessmentAttempts.

Suggested Mapping:

```
Assessment (1) ----- (*) Question
Assessment (1) ----- (*) AssessmentAttempt
```

### certification-service

Suggested Relationships:

- Certificate is an independent entity.
- userId and courseId should be stored only as logical references.
- No foreign key relationships should be created.

---

## 12. Cross-Service Data Consistency Notes

### Independent Databases

Each microservice owns and manages its own database.

The following databases are completely independent:

- user-service Database
- course-service Database
- enrollment-service Database
- progress-service Database
- assessment-service Database
- certification-service Database

No service can directly query another service's database.

### No Cross-Service Foreign Keys

Foreign key relationships across microservice databases are not allowed.

Instead of database relationships, services use logical reference IDs.

Example reference fields:

- userId
- courseId
- enrollmentId
- moduleId
- assessmentId

These IDs identify related records but do not enforce database constraints.

### Service API Validation

Before processing business operations, services validate external references through API calls.

Examples:

- enrollment-service validates learner information using user-service.
- enrollment-service validates course availability using course-service.
- progress-service validates enrollment before updating learner progress.
- assessment-service validates learner enrollment and progress eligibility.
- certification-service validates learner progress and assessment result before issuing a certificate.

### Local Transactions

- Each service manages transactions only within its own database.
- Distributed transactions are avoided for this MVP.
- If multiple services participate in a business workflow, each service completes its own transaction independently.

### Eventual Consistency

Business operations involving multiple services follow eventual consistency.

Example:

1. Learner completes course modules.
2. Progress-service updates learner progress.
3. Assessment-service validates progress before allowing assessment.
4. Certification-service validates assessment result.
5. Certificate is issued after all eligibility checks succeed.

### Data Integrity Rules

- User references must be validated through user-service.
- Course references must be validated through course-service.
- Enrollment references must be validated through enrollment-service.
- Assessment references must be validated through assessment-service.
- Services should never bypass another service to access its database.

---

## Summary

The Infy_LearnX data model follows microservices best practices by:

- Assigning clear ownership of entities to each service.
- Maintaining independent databases.
- Avoiding shared databases and cross-service foreign keys.
- Using logical reference IDs for cross-service relationships.
- Validating references through service APIs.
- Using local transactions with eventual consistency for distributed workflows.

---

**End of data-model.md**
