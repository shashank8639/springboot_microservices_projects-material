package com.data.jpa.many2many.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.jpa.many2many.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

	Optional<Role> findByRole(String role);
}
