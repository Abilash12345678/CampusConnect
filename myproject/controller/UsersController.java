package com.myproject.controller;

//import java.util.ArrayList;
//import java.util.List;
import java.util.Map;
//import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.myproject.dto.UsersDTO;
import com.myproject.model.Users;
import com.myproject.service.UsersServices;
import com.myproject.util.ResponseUtil;

@RestController
public class UsersController {
//	public static List<UsersDTO>listUsers=new ArrayList<>();
	@Autowired
	private UsersServices usersServices;

	@PostMapping("/usersave")
	@CrossOrigin(origins = "http://localhost:5173")
	public Map<String, Object> saveUser(@RequestBody UsersDTO usersDto) {
		Users users = usersServices.saveUser(usersDto);
		if (users != null) {
			return ResponseUtil.frameResponse("User added Successfully", HttpStatus.OK);
		}
		return ResponseUtil.frameResponse("Failed", HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/viewget")
	@CrossOrigin(origins = "http://localhost:5173")
	public Map<String, Object> getUser() {
		return ResponseUtil.frameResponse("User added Successfully", HttpStatus.OK, usersServices.getAllUsers());
	}
	@PutMapping("/update/{id}")
	@CrossOrigin(origins = "http://localhost:5173")
    public Map<String, Object> updateUser(@PathVariable Long id, @RequestBody UsersDTO usersDto) {
        Users updatedUser = usersServices.updateUser(id, usersDto);
        if (updatedUser != null) {
            return ResponseUtil.frameResponse("User updated Successfully", HttpStatus.OK);
        }
        return ResponseUtil.frameResponse("User not found or update failed", HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/delete/{id}")
    @CrossOrigin(origins = "http://localhost:5173")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        boolean deleted = usersServices.deleteUser(id);
        if (deleted) {
            return ResponseUtil.frameResponse("User deleted Successfully", HttpStatus.OK);
        }
        return ResponseUtil.frameResponse("User not found or deletion failed", HttpStatus.BAD_REQUEST);
    }
}


