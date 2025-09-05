package com.enrollment.exception;
public class StudentNotFoundException extends EnrollmentException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public StudentNotFoundException(Long studentId) {
        super("Student not found with ID: " + studentId);
    }
}