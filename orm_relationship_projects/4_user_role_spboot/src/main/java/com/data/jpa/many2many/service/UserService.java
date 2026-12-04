package com.data.jpa.many2many.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.data.jpa.many2many.model.Role;
import com.data.jpa.many2many.model.User;
import com.data.jpa.many2many.repository.RoleRepository;
import com.data.jpa.many2many.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {

	private UserRepository userRepository;
	private RoleRepository roleRepository;

	public User createUser(User user) {

		// if the user is the first person add admin role else add user role
		if(userRepository.count() == 0) {
			
			Role role = roleRepository.findByRole("ROLE_ADMIN")
					.orElseThrow(() -> new RuntimeException("Role not Found"));
			
			user.addRole(role);
			
		}
		
		return userRepository.save(user);
	}

	public List<User> findAll() {

		return userRepository.findAll();
	}

	public User assignRole(Long userId, Long roleId) {

		User user = userRepository.findById(userId)
				    .orElseThrow(() -> new RuntimeException("User not found"));
		
		Role role = roleRepository.findById(roleId)
					.orElseThrow(() -> new RuntimeException("Role not found"));
		
		user.addRole(role);
		
		return userRepository.save(user);
	}
	
	
	
	
}
