package com.enrollment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.enrollment.dto.CourseDto;
import com.enrollment.entity.Course;
import com.enrollment.exception.CourseNotFoundException;
import com.enrollment.repo.CourseRepository;

@Service
public class CourseService {

	private final CourseRepository courseRepository;

	public CourseService(CourseRepository courseRepository) {
		this.courseRepository = courseRepository;
	}

	public Course createCourse(CourseDto dto) {
		Course course = new Course();
		course.setTitle(dto.title());
		course.setDescription(dto.description());
		course.setCapacity(dto.capacity());

		return courseRepository.save(course);
	}

	// Read
	public Course getCourseById(Long id) {
		return courseRepository.findById(id).orElseThrow(() -> new CourseNotFoundException(id));
	}

	public List<Course> getAllCourses() {
		return courseRepository.findAll();
	}

	public List<Course> getAvailableCourses() {
		return courseRepository.findByEnrolledStudentsSizeLessThanCapacity();
	}

	// Update
	public Course updateCourse(Long id, CourseDto dto) {
		Course existingCourse = getCourseById(id);

		existingCourse.setTitle(dto.title());
		existingCourse.setDescription(dto.description());
		existingCourse.setCapacity(dto.capacity());

		return courseRepository.save(existingCourse);
	}

	public Course updateCourseCapacity(Long id, int newCapacity) {
		Course course = getCourseById(id);

		if (newCapacity < course.getEnrolledStudents().size()) {
			throw new IllegalArgumentException("New capacity cannot be less than current enrolled students ("
					+ course.getEnrolledStudents().size() + ")");
		}

		course.setCapacity(newCapacity);
		return courseRepository.save(course);
	}

	// Delete
	public void deleteCourse(Long id) {
		Course course = getCourseById(id);

		if (!course.getEnrolledStudents().isEmpty()) {
			throw new IllegalStateException("Cannot delete course with enrolled students. Unenroll students first.");
		}

		courseRepository.delete(course);
	}

	// Utility methods
	public int getEnrolledStudentCount(Long courseId) {
		return getCourseById(courseId).getEnrolledStudents().size();
	}

	public boolean isCourseFull(Long courseId) {
		Course course = getCourseById(courseId);
		return course.getEnrolledStudents().size() >= course.getCapacity();
	}

}