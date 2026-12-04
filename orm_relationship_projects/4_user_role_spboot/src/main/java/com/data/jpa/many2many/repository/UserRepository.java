package com.data.jpa.many2many.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.jpa.many2many.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	
	
}
