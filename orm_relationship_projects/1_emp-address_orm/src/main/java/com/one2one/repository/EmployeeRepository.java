package com.one2one.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.one2one.model.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
