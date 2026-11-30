package com.orm.one2many.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.orm.one2many.model.Course;
import com.orm.one2many.repository.CourseRepository;

@Service
public class CourseService {

	private CourseRepository courseRepository;

	public CourseService(CourseRepository courseRepository) {
		super();
		this.courseRepository = courseRepository;
	}

	public Course save(Course course) {

		return  courseRepository.save(course);
	}

	public List<Course> getAllCourses() {

		return courseRepository.findAll();
	}

	public Course getCourseById(Long id) {

		Optional<Course> optional = courseRepository.findById(id);
		
		if(optional.isPresent())
			return optional.get();
		
		return null;
	}
	
	
}
