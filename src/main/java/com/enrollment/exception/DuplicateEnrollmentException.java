package com.enrollment.exception;

public class DuplicateEnrollmentException extends EnrollmentException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DuplicateEnrollmentException(Long studentId, Long courseId) {
        super(String.format("Student %s is already enrolled in course %s", studentId, courseId));
    }
}