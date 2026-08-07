package com.infy.course.exception;

public class CourseNotApprovedException extends RuntimeException {
    public CourseNotApprovedException(String message) {
        super(message);
    }
}
