package com.dao;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


import com.config.Hibernate;
import com.entity.User;




public class UserDao {
	
      SessionFactory sf = Hibernate.getSessionFactory();
      
      public String  saveUser(User user) {
    	  Session session = sf.openSession();
    	  Transaction tr = session.beginTransaction();
    	  session.save(user);
    	  tr.commit();
    	  session.close();
    	  return "User Saved Success";
    	  
    	  
      }
      public String  updateUser(User user) {
    	  
    	  Session session = sf.openSession();
    	  Transaction tr = session.beginTransaction();
    	  User existingUser = session.get(User.class, user.getId());
    	  existingUser.setAddress(user.getAddress());
    	  existingUser.setEmail(user.getEmail());
    	  existingUser.setPassword(user.getPassword());;
    	  existingUser.setUsername(user.getUsername());;
    	  session.update(existingUser);
    	  tr.commit();
    	  session.close();
    	  
    	  return "user Updated Sucessfully";
      }
      
      public List<User> getAllUser() {
    	  Session session = sf.openSession();
//    	  HQL = Hibernate Query Lanagugae --- From User 
//    	  Dont give here table name give here entity class name
    	  List<User> users  =session.createQuery("from User").list();
    	  
    	  return users;
    	  
    }
      
      public String deleteUser(int id) {
    	  Session session = sf.openSession();
    	  Transaction tr = session.beginTransaction();
    	  
    	  User users = session.get(User.class, id);
    	  session.delete(users);
    	  tr.commit();
    	  
    	  return "Deleted";
    	  
      }
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      

}
