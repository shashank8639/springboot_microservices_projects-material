package com.orm.one2many.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.orm.one2many.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
