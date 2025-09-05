package com.enrollment.exception;
public class CourseFullException extends EnrollmentException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CourseFullException(Long courseId) {
        super("Course " + courseId + " has reached its maximum capacity");
    }
}