package com.enrollment.exception;

public class CourseNotFoundException extends EnrollmentException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CourseNotFoundException(Long courseId) {
		super("Course not found with ID: " + courseId);
	}
}