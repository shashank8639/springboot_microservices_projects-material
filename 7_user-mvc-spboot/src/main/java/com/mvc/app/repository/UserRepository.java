package com.mvc.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mvc.app.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
