package learning.spring.mvc.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Service;

import learning.spring.mvc.model.User;

@Service
public class UserService {
	List<User> listOfUsers = new ArrayList<>();
	
	private int userIdCounter = 0;
	
	public void addUser(User user) {
		user.setUserId(++userIdCounter);
		listOfUsers.add(user);
		System.out.println("UserService.addUser()");
	}
	
	public User getUserById(int userId) {
	    for (User user : listOfUsers) {
	        if (user.getUserId() == userId) {
	            return user;
	        }
	    }
	    return null;
	}
	
	public List<User> getAllUsers(){
		System.out.println("UserService.getAllUsers()");
		return listOfUsers;
	}
	
	public User updateUser(int userId, User updatedUser) {
		System.out.println("UserService.updateUser()");
		for(User userList: listOfUsers) {
			if(userList.getUserId()==userId) {
				userList.setUsername(updatedUser.getUsername());
				userList.setPassword(updatedUser.getPassword());
				userList.setAge(updatedUser.getAge());
				userList.setGender(updatedUser.getGender());
				userList.setAddress(updatedUser.getAddress());
				userList.setEmail(updatedUser.getEmail());
				
				System.out.println(userList);
				return userList;
			}
		}
		return null;
	}
	
	public boolean deleteUser(int userId) {
		System.out.println("UserService.deleteUser()");
		Iterator<User> iterator = listOfUsers.iterator();
		 while(iterator.hasNext()) {
			 User user = iterator.next();
			 if(user.getUserId() == userId) {	
				 iterator.remove();
				 return true;
			 }
		 }
		 return false;
	}
	public User validateUser(String username, String password) {
		// TODO Auto-generated method stub
		System.out.println("UserService.validateUser()");
		for(User user: listOfUsers) {
			if(user.getUsername().equals(username) && user.getPassword().equals(password)) {
				return user;
			}
		}
		return null;
	}
	
}
