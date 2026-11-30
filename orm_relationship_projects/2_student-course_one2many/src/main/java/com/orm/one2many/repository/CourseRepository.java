package com.orm.one2many.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.orm.one2many.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}