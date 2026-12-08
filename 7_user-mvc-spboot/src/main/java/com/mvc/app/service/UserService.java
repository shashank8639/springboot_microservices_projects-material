package com.mvc.app.service;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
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

	public User getUserById(Long id) {
		Optional<User> optional = userRepository.findById(id);
		if(optional.isPresent())
			return optional.get();

		return null;
	}

	public void updateUser(Long id, User user) {
		User existingUser = this.getUserById(id);
		
		if(existingUser != null) {
			existingUser.setName(user.getName());
			existingUser.setEmail(user.getEmail());
			existingUser.setCity(user.getCity());
			
			userRepository.save(existingUser);
			return;
		}
		
		return;
		
	}
}
