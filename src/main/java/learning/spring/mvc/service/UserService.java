package learning.spring.mvc.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import learning.spring.mvc.dao.UserDAO;
import learning.spring.mvc.model.User;

@Service
public class UserService {
	
	@Autowired
	public UserDAO userDAO;
	
	@Transactional
	public void addUser(User user) {
		System.out.println("UserService.addUser()");
		userDAO.addUser(user);
	}
	
	public User getUserById(int userId) {
		System.out.println("UserService.getUserById()");
	    return userDAO.getUserById(userId);
	}
	
	public List<User> getAllUsers(){
		System.out.println("UserService.getAllUsers()");
		return userDAO.getAllUsers();
	}
	
	@Transactional
	public User updateUser(int userId, User updatedUser) {
		System.out.println("UserService.updateUser()");
		User existingUser = userDAO.getUserById(userId);
		
		if(existingUser!=null) {
			existingUser.setUsername(updatedUser.getUsername());
			existingUser.setPassword(updatedUser.getPassword());
			existingUser.setGender(updatedUser.getGender());
			existingUser.setAddress(updatedUser.getAddress());
			existingUser.setAge(updatedUser.getAge());
			existingUser.setEmail(updatedUser.getEmail());
			
			userDAO.updateUser(existingUser);
			
			return existingUser;
		}
		return null;
	}
	
	@Transactional
	public boolean deleteUser(int userId) {
		System.out.println("UserService.deleteUser()");
		 User user = userDAO.getUserById(userId);
		 
		 if(user!=null) {
			 userDAO.DeleteUser(user);
			 return true;
		 }
		 return false;
	}
	public User validateUser(String username, String password) {
		// TODO Auto-generated method stub
		System.out.println("UserService.validateUser()");
		return userDAO.validateUser(username, password);
	}
	
}
