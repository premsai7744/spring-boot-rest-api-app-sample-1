package com.premit.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.premit.dto.UserDto;

@RestController
public class UserRegistrationController {
	
	@PostMapping("/register")
	public String userRegistration(@RequestBody UserDto userDto) {
		System.out.println(userDto.getEmailId());
		System.out.println(userDto.getMobile());
		System.out.println(userDto.getPassword());
		System.out.println(userDto.getUsername());
		return "user registered successfully..";
	}
}
