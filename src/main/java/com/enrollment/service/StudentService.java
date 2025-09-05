package com.enrollment.service;

import java.util.List;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.enrollment.constants.Role;
import com.enrollment.dto.StudentRegistrationDto;
import com.enrollment.entity.Course;
import com.enrollment.entity.Student;
import com.enrollment.exception.EmailAlreadyExistsException;
import com.enrollment.exception.StudentNotFoundException;
import com.enrollment.repo.StudentRepository;

@Service
public class StudentService {

	private final StudentRepository studentRepository;

	private final PasswordEncoder passwordEncoder;

	public StudentService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
		this.studentRepository = studentRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public Student registerStudent(StudentRegistrationDto dto) {

		if (studentRepository.existsByEmail(dto.email())) {
			throw new EmailAlreadyExistsException(dto.email());
		}

		Student student = new Student();
		student.setEmail(dto.email());
		student.setPassword(passwordEncoder.encode(dto.password()));
		student.setFirstName(dto.firstName());
		student.setLastName(dto.lastName());
		student.setRole(Role.ROLE_STUDENT);

		return studentRepository.save(student);
	}

	public Set<Course> getEnrolledCourses(Long studentId) {
		Student student = getStudentById(studentId);
		return student.getEnrolledCourses(); // or getEnrolledCourses() depending on your entity
	}

	public Student getStudentById(Long id) {
		return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
	}

	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	public void deleteStudent(Long id) {
		Student student = getStudentById(id);
		studentRepository.delete(student);
	}

}