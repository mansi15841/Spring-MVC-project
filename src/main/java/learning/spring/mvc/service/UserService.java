package learning.spring.mvc.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import learning.spring.mvc.model.User;

@Service
public class UserService {
	 
	Map<Integer, User> allUsers = new HashMap<>();
	
	public void addUser(User user) {
		allUsers.put(user.getId(), user);
		System.out.println("UserService.addUser()");
	}

	public User validateUser(int id) {
		// TODO Auto-generated method stub
		System.out.println("UserService.validateUser()");
		
		return allUsers.get(id);
	}

	public Map<Integer, User> getAllUsers() {
		// TODO Auto-generated method stub
		return allUsers;
	}
	
}
