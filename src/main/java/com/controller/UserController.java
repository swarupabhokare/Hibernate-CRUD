package com.controller;

import java.util.List;

import com.entity.User;
import com.service.UserService;

public class UserController {
	
	UserService service = new UserService();
	
	public String  saveUser(User user ) {
		
		return service.saveUser( user);
		
	}
	public String  updateUser(User user) {
		return service.updateUser(user);
	}
	public List<User> getAllUser() {
		return service.getAllUser();
	}
	
	public String deleteUser(int id) {
		return service.deleteUser(id);
	}

}
