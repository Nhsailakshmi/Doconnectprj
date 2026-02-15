package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Pojoclass.PatientSignupdetails;

@RestController
public class Patientdetails {
	
	@GetMapping("/patientinfo")
	public String getMethod(@RequestParam String V)
	{
		
		
		
		return"ok"+ V;
	}
	
	@PostMapping("/patientSignup")
	public String patientSignup(@RequestBody PatientSignupdetails dataSignup)
	{
		return "Sucessfully Signup Details" +dataSignup.toString();
		
	}

}
