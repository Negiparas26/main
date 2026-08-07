package com.infy.enrollment.exception;

public class CourseNotApprovedException extends RuntimeException {
    public CourseNotApprovedException(String message) {
        super(message);
    }
}
