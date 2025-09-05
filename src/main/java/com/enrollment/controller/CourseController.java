package com.enrollment.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.enrollment.dto.CourseDto;
import com.enrollment.entity.Course;
import com.enrollment.service.CourseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:3000")
public class CourseController {

	private final CourseService courseService;

	public CourseController(CourseService courseService) {
		this.courseService = courseService;
	}

	//  Create a course
	@PostMapping("/courses")
	public ResponseEntity<Course> createCourse(@Valid @RequestBody CourseDto dto) {
		Course course = courseService.createCourse(dto);
		return ResponseEntity.ok(course);
	}

	//  Get all courses
	@GetMapping("/courses")
	public ResponseEntity<List<Course>> getAllCourses() {
		return ResponseEntity.ok(courseService.getAllCourses());
	}

	//  Get a course by ID
	@GetMapping("/courses/{id}")
	public ResponseEntity<Course> getCourseById(@PathVariable("id") Long id) {
		return ResponseEntity.ok(courseService.getCourseById(id));
	}

	//  Update course info
	@PutMapping("/courses/{id}")
	public ResponseEntity<Course> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseDto dto) {
		return ResponseEntity.ok(courseService.updateCourse(id, dto));
	}

	//  Update course capacity
	@PatchMapping("/courses/{id}/capacity")
	public ResponseEntity<Course> updateCapacity(@PathVariable Long id, @RequestParam int newCapacity) {
		return ResponseEntity.ok(courseService.updateCourseCapacity(id, newCapacity));
	}

	//  Delete a course
	@DeleteMapping("/courses/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
		courseService.deleteCourse(id);
		return ResponseEntity.ok("Course deleted successfully");
	}

	//  Get available (not full) courses
	@GetMapping("/courses/available")
	public ResponseEntity<List<Course>> getAvailableCourses() {
		return ResponseEntity.ok(courseService.getAvailableCourses());
	}
}