package com.orm.one2many.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.orm.one2many.model.Student;
import com.orm.one2many.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}

	// 1. Register a new student (Just basic info, no courses yet)
    @PostMapping
    public Student registerStudent(@RequestBody Student student) {

        return studentService.saveStudent(student);
    }

    // 2. Get student details (along with their enrolled courses)
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // 3. Enroll an existing student into an existing course
    @PostMapping("/{studentId}/courses/{courseId}")
    public Student enrollInCourse(
            @PathVariable Long studentId, 
            @PathVariable Long courseId) {
        
        return studentService.enrollCourse(studentId, courseId);

    }
}