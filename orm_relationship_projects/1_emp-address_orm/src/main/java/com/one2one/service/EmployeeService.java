package com.one2one.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.one2one.model.Employee;
import com.one2one.repository.AddressRepository;
import com.one2one.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private EmployeeRepository employeeRepository;
	private AddressRepository addressRepository;
	
	public EmployeeService(EmployeeRepository employeeRepository
			,AddressRepository addressRepository) {
		super();
		this.employeeRepository = employeeRepository;
		this.addressRepository = addressRepository;
	}

	public Employee save(Employee employee) {

		System.out.println(employee);
		
		//first save address so address id will be as foreignKey
//		addressRepository.save(employee.getAddress());
		
		return employeeRepository.save(employee);
	}

	public Employee getEmployeeById(Long id) {

		Optional<Employee> optional = employeeRepository.findById(id);
		
		if(optional.isPresent())
			return optional.get();
		
		return null;
	}

	public String removeEmployeeById(Long id) {
		Employee emp = this.getEmployeeById(id);
		
		if(emp == null) {
			System.out.println("Emp with id: "+id+" does'nt exist");
			return null;
		}
		employeeRepository.delete(emp);
		
		return "Emp with id: "+id+" is removed";
	}

	
}
