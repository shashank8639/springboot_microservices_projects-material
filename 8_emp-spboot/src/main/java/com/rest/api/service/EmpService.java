package com.rest.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rest.api.exception.EmailAlreadyExistsException;
import com.rest.api.exception.ResourceNotFoundException;
import com.rest.api.model.Emp;
import com.rest.api.repository.EmpRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmpService {

	private final EmpRepository empRepository;

	public Emp save(Emp emp) {

		Optional<Emp> existing = empRepository.findByEmail(emp.getEmail());
		if(existing.isPresent())
			throw new EmailAlreadyExistsException("The email id: "+emp.getEmail()+" already used.");
		
		
		return empRepository.save(emp);
	}

	public List<Emp> getAll() {

		return empRepository.findAll();
	}

	public Emp getEmp(Long id) {
		Optional<Emp> optional = empRepository.findById(id);
		
		if(optional.isEmpty())
			throw new ResourceNotFoundException("The emp with id: "+id+" not found");
		
		
		if(optional.isPresent())
			return optional.get();
		
		return null;
	}

	public void removeEmp(Long id) {
		Emp emp = this.getEmp(id);
		
		empRepository.delete(emp);
	}
}
