package com.rest.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rest.api.model.Emp;

public interface EmpRepository extends JpaRepository<Emp, Long> {

	Optional<Emp> findByEmail(String email);

}
