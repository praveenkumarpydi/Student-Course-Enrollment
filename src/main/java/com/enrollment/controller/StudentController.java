package com.enrollment.controller;

import java.util.List;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.enrollment.dto.StudentRegistrationDto;
import com.enrollment.entity.Course;
import com.enrollment.entity.Student;
import com.enrollment.service.EnrollmentService;
import com.enrollment.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

	private final StudentService studentService;
	private final EnrollmentService enrollmentService;

	public StudentController(StudentService studentService, EnrollmentService enrollmentService) {
		this.studentService = studentService;
		this.enrollmentService = enrollmentService;
	}

	//  Register a new student
	@PostMapping("/register")
	public ResponseEntity<Student> register(@Valid @RequestBody StudentRegistrationDto dto) {
		System.out.println();
		return ResponseEntity.ok(studentService.registerStudent(dto));
	}

	//  Enroll student into a course
	@PostMapping("/{studentId}/enroll/{courseId}")
	public ResponseEntity<Void> enroll(@PathVariable("studentId") Long studentId, @PathVariable("courseId") Long courseId) {
		enrollmentService.enrollStudent(studentId, courseId);
		return ResponseEntity.ok().build();
	}

	//  Get courses a student is enrolled in
	@GetMapping("/{id}/courses")
	public ResponseEntity<Set<Course>> getEnrolledCourses(@PathVariable Long id) {
		Set<Course> courses = studentService.getEnrolledCourses(id);
		return ResponseEntity.ok(courses);
	}

	//  Get all students (optional for admin or test purposes)
	@GetMapping
	public ResponseEntity<List<Student>> getAllStudents() {
		return ResponseEntity.ok(studentService.getAllStudents());
	}

	//  Get student by ID
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
		return ResponseEntity.ok(studentService.getStudentById(id));
	}

	//  Unenroll from course (optional)
	@DeleteMapping("/{studentId}/unenroll/{courseId}")
	public ResponseEntity<Void> unenroll(@PathVariable Long studentId, @PathVariable Long courseId) {
		enrollmentService.unenrollStudent(studentId, courseId);
		return ResponseEntity.noContent().build();
	}

	//  Delete student (optional)
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
		studentService.deleteStudent(id);
		return ResponseEntity.noContent().build();
	}

}