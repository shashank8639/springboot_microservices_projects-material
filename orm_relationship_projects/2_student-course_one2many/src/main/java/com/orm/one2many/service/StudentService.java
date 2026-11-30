package com.orm.one2many.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.orm.one2many.model.Course;
import com.orm.one2many.model.Student;
import com.orm.one2many.repository.CourseRepository;
import com.orm.one2many.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
		super();
		this.studentRepository = studentRepository;
		this.courseRepository = courseRepository;
	}

	// 1. Register a new student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // 2. Fetch student details by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // 3. Enroll an existing student into an existing course from the catalog
    @Transactional
    public Student enrollCourse(Long studentId, Long courseId) {
        // Fetch the student
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        // Fetch the course
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        // Attach the course using the helper method to maintain bidirectional synchronization
        student.addCourse(course);

        // Save the student (Hibernate updates the foreign key student_id on the course table)
        return studentRepository.save(student);
    }
}
