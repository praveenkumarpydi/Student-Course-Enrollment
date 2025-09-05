package com.enrollment.dto;

import java.util.Set;

public record CourseDto(Long id, String title, String description, Integer capacity, Set<Long> enrolledStudentIds) {
	
}
