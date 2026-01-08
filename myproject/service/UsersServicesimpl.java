package com.myproject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myproject.dto.UsersDTO;
import com.myproject.model.Users;
import com.myproject.repository.UsersRepsitory;

@Service
public class UsersServicesimpl implements UsersServices {
@Autowired
    private UsersRepsitory usersRepository;
	@Override
	public Users saveUser(UsersDTO usersDTO) {
		// TODO Auto-generated method stub
		Users users=new Users();
		users.setEmail(usersDTO.getEmail());
//		users.setId(usersDTO.getId());
		users.setName(usersDTO.getName());
		try {
			Users savedUser=usersRepository.save(users);
			return savedUser;
		}catch(Exception e){
			System.err.println(e.getMessage());
			return null;
			
		}
//		return usersRepository.save(user);
	}

	@Override
	public List<Users> getAllUsers() {
		return usersRepository.findAll();
	}
	@Override
	public Users updateUser(Long id, UsersDTO usersDTO) {
	    Optional<Users> optionalUser = usersRepository.findById(id);
	    if (optionalUser.isPresent()) {
	        Users users = optionalUser.get();
	        // ✅ Overwrite old values with new ones
	        users.setName(usersDTO.getName());
	        users.setEmail(usersDTO.getEmail());
	        return usersRepository.save(users); // ✅ Save updated
	    } else {
	        return null; // User not found
	    }
	}
	@Override
	public boolean deleteUser(Long id) {
	    if (usersRepository.existsById(id)) {
	        usersRepository.deleteById(id);
	        return true;
	    } else {
	        return false; // Not found
	    }
	}


}
