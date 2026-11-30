package com.orm.one2many.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.orm.one2many.model.Course;
import com.orm.one2many.repository.CourseRepository;
import com.orm.one2many.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private CourseService courseService;

    public CourseController(CourseService courseService) {
		super();
		this.courseService = courseService;
	}

	// 1. Create a new course in the catalog
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        
        return courseService.save(course);
    }

    // 2. Get all available courses (for students to view/browse)
    @GetMapping
    public List<Course> getAllCourses() {
        
        return courseService.getAllCourses();
    }

    // 3. Get a specific course by ID
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }
}
