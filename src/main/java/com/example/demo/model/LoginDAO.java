package com.example.demo.model;

import org.springframework.stereotype.Component;

@Component
public class LoginDAO {
	
	public boolean checkUsernameAndPassword(String username, String pwd) {
		if("jerry666".equals(username) && "ppwd".equals(pwd) ) {
			return true;
		}
		
		return false;
	}

}

