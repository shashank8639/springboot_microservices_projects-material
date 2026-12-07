package com.mvc.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mvc.app.model.User;
import com.mvc.app.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	
	public List<User> getAllUsers() {

		return userRepository.findAll();
	}

	public User saveUser(User user) {

		return userRepository.save(user);
	}
}
