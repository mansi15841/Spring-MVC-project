package learning.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api2")
public class WelcomeController2 {
	
	@RequestMapping("/")
	public String hello() {
		System.out.println("Welcome Controller.hello()");
		return "index11";
	}
	
	@RequestMapping("/getData")
	@ResponseBody
	public String queryParameter(@RequestParam(name = "user", defaultValue = "default-user") String username, 
								 @RequestParam(name = "pass") String password) {
		if(password.equals("admin")) {
			System.out.println("Logged-In "+username+" successfully");
			return "Logged-In successfully";
		}
		else{
			System.out.println("Wrong password "+username);
			return "password is Invalid";
		}
	}
	
	@RequestMapping("/getUser/{id}")
	@ResponseBody
	public String getUserById(@PathVariable(name = "id") Long id) {
		System.out.println("WelcomeController.getUserById: "+id);
		return "Hi Mr. this is your profile information and your user id is: "+id;
	}
}
