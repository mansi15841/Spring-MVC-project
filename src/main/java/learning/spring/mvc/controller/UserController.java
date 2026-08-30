package learning.spring.mvc.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import learning.spring.mvc.model.User;
import learning.spring.mvc.service.UserService;

@Controller
public class UserController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("/signup")
	public String showSignupForm(Model model) {
		
		model.addAttribute("user",new User());
		return "signup";
	}
	
	@GetMapping("/login")
	public String showLoginForm(Model model) {
		
		model.addAttribute("user",new User());
		return "login";
	}
	
	
	@PostMapping("/login")
	@ResponseBody
	public User loginUser(@RequestParam("username") String username, @RequestParam("password") String password, Model model) {
		
		System.out.println("UserShowByRequestParam");
		User validateuser = userService.validateUser(username,password);
		System.out.println(validateuser);
		model.addAttribute("user",validateuser);
		if(validateuser!=null) {
			return validateuser;
		}
		return null;
	}
	
	@PostMapping("/signup")
	public String registerUser(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
		userService.addUser(user);
		System.out.println(user);
		return "signup";
	}
	
//	to get json response
	@GetMapping("/getUsers")
	@ResponseBody
	public List<User> getAllUsers(Model model) {
		return userService.getAllUsers();
	}
	
//	to get jsp response
	@GetMapping("/users")
	public String showUsers(Model model) {
	    model.addAttribute("users", userService.getAllUsers());
	    return "users";
	}
	
	@GetMapping("/updateUser/{userId}")
	public String showUpdateForm(@PathVariable("userId") int userId, Model model) {

	    User user = userService.getUserById(userId);

	    model.addAttribute("user", user);

	    return "updatedUser";
	}
	
	@PostMapping("/updateUser/{userId}")
	@ResponseBody
	public User updateUser(@PathVariable("userId") int userId, @ModelAttribute User updatedUser, Model model) {
		User user = userService.updateUser(userId, updatedUser);
		model.addAttribute("user", user);
		return user;
	}
	
	@PostMapping("/deleteUser/{userId}")
	@ResponseBody
	public String deleteUser(@PathVariable("userId") int userId) {
	    boolean deleted = userService.deleteUser(userId);
	    if (deleted) {
	        return "User deleted successfully";
	    }
	    return "User not found";
	}
}
