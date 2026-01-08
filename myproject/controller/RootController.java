package com.myproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {
	@GetMapping("/")
	public String getRoot() {
		return "Spring application Running...";
	}
	@GetMapping("/users")
	public String[] getUsers() {
		String[] names= {"tony","Stack"};
		return names;
	}
//	@GetMapping("/client")
//	public double getClient() {
//		return 234.567*234.5678;
//	}
//	@GetMapping("/member")
//	public long getMember() {
//		return 289398884*238300;
//	
//	}
	@GetMapping("/usersbyindex/{index}")
	public String getUsersbyIndex(@PathVariable int index) {
		String[] names= {"tony","Stack"};
		try {
			return names[index];
			}
		catch(Exception e) {
			return "Unable to load the data from index" + index;
			
		}	
	}
}

