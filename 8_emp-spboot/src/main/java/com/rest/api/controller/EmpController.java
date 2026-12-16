package com.rest.api.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rest.api.model.Emp;
import com.rest.api.service.EmpService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/emps")
@AllArgsConstructor
public class EmpController {

	private final EmpService empService;
	
	@PostMapping
	public ResponseEntity<Emp> saveEmp(@RequestBody Emp emp) {

		Emp savedUser = empService.save(emp);
		URI location = URI.create("api/emps/"+savedUser.getId());
		
		return ResponseEntity.created(location) //201
				  .body(savedUser);
	}
	
	@GetMapping
	public ResponseEntity<List<Emp>> getEmps() {

		return ResponseEntity.ok(empService.getAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Emp> getEmp(@PathVariable Long id) {

		return ResponseEntity.ok(empService.getEmp(id));
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> removeEmp(@PathVariable Long id) {

		empService.removeEmp(id);
		return ResponseEntity.noContent().build();
	}
}
