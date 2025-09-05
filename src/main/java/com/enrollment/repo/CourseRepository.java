package com.enrollment.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.enrollment.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

	List<Course> findByTitleContainingIgnoreCase(String title);

	@Query("SELECT c FROM Course c WHERE SIZE(c.enrolledStudents) < c.capacity")
	List<Course> findByEnrolledStudentsSizeLessThanCapacity();
}
