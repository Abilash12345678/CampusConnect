package com.myproject.service;

import java.util.List;

import com.myproject.dto.UsersDTO;
import com.myproject.model.Users;

public interface UsersServices {
	public Users saveUser(UsersDTO usersDTO);
	public List <Users> getAllUsers();
	Users updateUser(Long id, UsersDTO usersDto);
    boolean deleteUser(Long id);

}
