package learning.spring.mvc.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import learning.spring.mvc.model.User;
import learning.spring.mvc.service.UserService;

@Controller
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/addUser")
	@ResponseBody
	public User showSignupForm(@RequestBody User user) {
		
		userService.addUser(user);
		return user;
	}
	
	@GetMapping("/getUser/{id}")
	@ResponseBody
	public User showLoginForm(@PathVariable(name = "id") int id) {
		
		return userService.validateUser(id);
		
	}
	
	@GetMapping("/getAllUsers")
	@ResponseBody
	public Map<Integer, User> getAllUsers() {
		return userService.getAllUsers();
	}
	
}
