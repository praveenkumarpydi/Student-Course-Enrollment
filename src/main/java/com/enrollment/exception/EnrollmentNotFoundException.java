package com.enrollment.exception;

public class EnrollmentNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public EnrollmentNotFoundException(Long studentId, Long courseId) {
		super("Enrollment not found for Student ID: " + studentId + " and Course ID: " + courseId);
	}

}
