package com.myproject.controller1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
	@GetMapping("/main")
	public String getMain() {
		return "Controller is Starting";
	}

	@SuppressWarnings("finally")
	@GetMapping("//add")
	public String getAdd() {
		String[] add = { "Abi", "Es", "lash", "wari" };
		try {
			return add[0] + add[4];
		}

		catch (Exception e) {
			return "Array Index Out of Bond";
		} finally {
			return add[0] + add[1] + add[2] + add[3];
		}
	}

	@GetMapping("/mark")
	public int getMark(@RequestParam int mark) {
		//int[] salary = { 500000, 300000, 20000, 10000 };
		return mark / 500 * 100;

	}
}
