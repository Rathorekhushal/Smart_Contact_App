package com.smart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user/index")
public class UserController {
	
	public String dashboard() {
		
		return "user_dashboard";
	}

}
