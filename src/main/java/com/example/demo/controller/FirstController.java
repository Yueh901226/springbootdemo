package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.LightBean;
import com.example.demo.model.LoginDAO;
import com.example.demo.model.Phone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class FirstController {
	
	@Autowired
	private Phone phone;
	
	@Autowired
	private LightBean lightBean;
	
	private LoginDAO loginDAO;
	
	// 建構子注入
	public FirstController(LoginDAO loginDAO) {
		this.loginDAO = loginDAO;
	}

	@GetMapping("/test1")
	public String test1() {
		return "ok666中文😎😎(●'◡'●)";
	}
	
	@GetMapping("/test2")
	public String test2() {
		boolean result = loginDAO.checkUsernameAndPassword("jerry666", "ppwd");
		
		if(result) {
			return "登入成功";
		}
		
		return "登入失敗";
	}
	
	@GetMapping("/test3")
	public LightBean test3() {
		return lightBean;
	}
	
	@GetMapping("/test4")
	public Phone test4() {
		return phone;
	}
	
	
}
