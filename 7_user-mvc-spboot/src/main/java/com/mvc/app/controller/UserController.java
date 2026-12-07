package com.mvc.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.app.model.User;
import com.mvc.app.service.UserService;

import lombok.AllArgsConstructor;

@Controller
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

	private final UserService userService;
	
	@GetMapping
	public ModelAndView getUsers() {

		ModelAndView mv = new ModelAndView();
		
		//set view name(html filename)
		mv.setViewName("users");
		//setting object or objects to MV
		mv.addObject("users", userService.getAllUsers());
		
		return mv;
	}
	
	@GetMapping("/add")
	public String showAddForm(Model model) {

		model.addAttribute("user", new User());
		
		return "add-user";
	}
	
	@PostMapping("/save")
	public String saveUser(@ModelAttribute("user") User user) {

		userService.saveUser(user);
		
		return "redirect:/users";
	}
	
}
