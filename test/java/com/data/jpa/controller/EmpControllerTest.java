package com.data.jpa.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import com.data.jpa.model.Emp;
import com.data.jpa.service.EmpService;

@WebMvcTest(EmpController.class)
public class EmpControllerTest {

	//In testing field injection is recommended
	
	@MockitoBean
	private EmpService service;
	
	//to simulate http calls
	@Autowired
	private MockMvc mockMvc;
	
	//to configure Emp entity use junit
	
	@Test
	void testCreateEmployee() throws Exception {

		Emp emp = new Emp(1l, "Ravi", "ravi2@gmail.com", 25, 60000);
		
		//stubbing - When some action done expect respons stub return
		//testing source (service layer)
		when(service.save(any(Emp.class))).thenReturn(emp);
		
		//start testing mvc
		String json = """
				  {
					 "name": "Ravi",
					 "email": "ravi2@gmail.com",
					 "age": 25,
					 "salary": 60000
					}
				""";
		// in return after sending object expect json as response
		
		mockMvc.perform(post("/api/employees")
				.contentType(MediaType.APPLICATION_JSON)
				.content(json))
		.andDo(print())
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.name").value("Ravi"));
			
		
	}
	
	@Test
	void testGetEmp() throws Exception {
		
		//unit object
		Emp emp = new Emp(1l, "Shiva", "shiva2@gmail.com", 26, 60000);

		//stub
		when(service.getById(1l)).thenReturn(emp);
		
		
		//now service is clear test mvc controller
		mockMvc.perform(get("/api/employees/1"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.id").value(1))
		.andExpect(jsonPath("$.name").value("Shiva"))
		.andExpect(jsonPath("$.salary").value(60000));
	}
	
	@Test
	void testEmpNotFound() throws Exception {
		
		//stub
		when(service.getById(100l))
		.thenThrow(new ResponseStatusException(
				HttpStatus.NOT_FOUND,
				"Emp with id: 101 not Found"));
		
		
		//now service is clear test mvc controller
		mockMvc.perform(get("/api/employees/100"))
		.andExpect(status().isNotFound());
		
	}
}
