package com.data.jpa.many2many.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.jpa.many2many.model.User;
import com.data.jpa.many2many.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
	
	private UserService userService;
	
	@PostMapping
	public User createUser(@RequestBody User user) {

		return userService.createUser(user);
	}
	
	@GetMapping
	public List<User> getUsers() {

		return userService.findAll();
	}
	
	@PostMapping("/{userId}/role/{roleId}")
	public User assignRole(
			@PathVariable Long userId,
			@PathVariable Long roleId
			) {

		return userService.assignRole(userId, roleId);
	}
	
	@DeleteMapping("/{userId}/role/{roleId}")
	public void removeRole(
			@PathVariable Long userId,
			@PathVariable Long roleId
			) {

		//assignment
	}
	
	@GetMapping("/by-role/{roleName}")
	public void byRole() {

		// Assignment
	}
	

}
