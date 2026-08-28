package com.nit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestControllerClass 
{
	
	@GetMapping("/loginPage")
	public String getMsg()
	{
		return "LoginForm";
	}
	@GetMapping("/registerPage")
	public String register()
	{
		return "registrationForm";
	}
	@GetMapping("/bal")
	public String balance()
	{
		return "your balance";
	}
	
	@GetMapping("/acc")
	public String accountNo()
	{
		return "your Account no";
	}
	

}
