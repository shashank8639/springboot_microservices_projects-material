package com.data.jpa.many2many.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.data.jpa.many2many.model.Role;
import com.data.jpa.many2many.repository.RoleRepository;

import lombok.AllArgsConstructor;

@Configuration
@AllArgsConstructor
public class DataInitializer implements CommandLineRunner {

	private RoleRepository roleRepository;
	
	@Override
	public void run(String... args) throws Exception {

		if(roleRepository.count() == 0) {
			
			Role admin = new Role();
			admin.setRole("ROLE_ADMIN");
			
			
			Role manager = new Role();
			manager.setRole("ROLE_MANAGER");
			
			Role user = new Role();
			user.setRole("ROLE_USER");
			
			roleRepository.saveAll(List.of(admin, manager, user));
			
		} else {
			System.out.println("All roles exists in Table");
		}
	}

}
