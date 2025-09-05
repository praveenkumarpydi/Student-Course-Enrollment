package com.enrollment.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.enrollment.entity.Course;
import com.enrollment.entity.Student;
import com.enrollment.exception.CourseFullException;
import com.enrollment.exception.CourseNotFoundException;
import com.enrollment.exception.DuplicateEnrollmentException;
import com.enrollment.exception.EnrollmentNotFoundException;
import com.enrollment.exception.StudentNotFoundException;
import com.enrollment.repo.CourseRepository;
import com.enrollment.repo.StudentRepository;

@Service
public class EnrollmentService {

	private final StudentRepository studentRepository;

	private final CourseRepository courseRepository;

	public EnrollmentService(StudentRepository studentRepository, CourseRepository courseRepository) {
		super();
		this.studentRepository = studentRepository;
		this.courseRepository = courseRepository;
	}

	@Transactional
	public void enrollStudent(Long studentId, Long courseId) {
		Student student = studentRepository.findById(studentId)
				.orElseThrow(() -> new StudentNotFoundException(studentId));

		Course course = courseRepository.findById(courseId)
				.orElseThrow(() -> new CourseNotFoundException(courseId));

		if (student.getEnrolledCourses().contains(course)) {
			throw new DuplicateEnrollmentException(studentId, courseId);
		}

		if (course.getEnrolledStudents().size() >= course.getCapacity()) {
			throw new CourseFullException(courseId);
		}

		student.getEnrolledCourses().add(course);
		course.getEnrolledStudents().add(student);

		studentRepository.save(student);
		courseRepository.save(course);
	}

	// Unenrollment method similar to above
	@Transactional
	public void unenrollStudent(Long studentId, Long courseId) {
		Student student = studentRepository.findById(studentId)
				.orElseThrow(() -> new StudentNotFoundException(studentId));

		Course course = courseRepository.findById(courseId).orElseThrow(() -> new CourseNotFoundException(courseId));

		// Null check and condition to see if the student is enrolled in the course
		if (student.getEnrolledCourses() == null || !student.getEnrolledCourses().contains(course)) {
			throw new EnrollmentNotFoundException(studentId, courseId);
		}

		student.getEnrolledCourses().remove(course);
		course.getEnrolledStudents().remove(student);

		studentRepository.save(student);
		courseRepository.save(course);
	}

}