package com.service;

import java.util.List;

import com.dao.UserDao;
import com.entity.User;

public class UserService {
	
	UserDao dao = new UserDao();
	public String  saveUser(User user ) {
		
		String msg = dao.saveUser(user);
		
		return msg;
	}
	public String updateUser(User user) {
		return dao.updateUser(user);
		
	}
	public List<User> getAllUser() {
		return dao.getAllUser();
	}
	
	public String deleteUser(int id) {
		return dao.deleteUser(id);
		
	}

}
