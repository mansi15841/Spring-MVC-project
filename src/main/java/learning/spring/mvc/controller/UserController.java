package learning.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import learning.spring.mvc.model.User;

@Controller
public class UserController {
	
	@GetMapping("/signup")
	public String showSignupForm(Model model) {
		
		model.addAttribute("user",new User());
		return "signup";
	}
	
//	@PostMapping("/signup")
//	public String registerUserByRequestParam(HttpServletRequest request) {
//		
//		String username = request.getParameter("username");
//		String password = request.getParameter("password");
//		String age = request.getParameter("age");
//		String gender = request.getParameter("gender");
//		String address = request.getParameter("address");
//		String email = request.getParameter("email");
//		
//		User user = new User();
//		user.setUsername(username);
//		user.setPassword(password);
//		user.setGender(gender);
//		user.setEmail(email);
//		user.setAge(Integer.parseInt(age));
//		user.setAddress(address);
//		System.out.println(user);
//		
//		System.out.println("Name is: "+username);
//		System.out.println("password is: "+password);
//		System.out.println("gender is: "+gender);
//		System.out.println("age is: "+age);
//		System.out.println("address is: "+address);
//		System.out.println("email is: "+email);
//		return "admin";
//	}
	
//	@PostMapping("/signup")
//	public String registerUserByRequestParam(@RequestParam("username") String username, @RequestParam("password") String password,
//			@RequestParam("gender") String gender, @RequestParam("age") int age, @RequestParam("address") String address, 
//			@RequestParam("email") String email) {
//		
//		User user = new User();
//		user.setUsername(username);
//		user.setPassword(password);
//		user.setGender(gender);
//		user.setEmail(email);
//		user.setAge(age);
//		user.setAddress(address);
//		System.out.println(user);
//		
//		System.out.println("Name is: "+username);
//		System.out.println("password is: "+password);
//		System.out.println("gender is: "+gender);
//		System.out.println("age is: "+age);
//		System.out.println("address is: "+address);
//		System.out.println("email is: "+email);
//		return "admin";
//	}
	
	@PostMapping("/signup")
	public String registerUserByModelAttribute(@ModelAttribute("user") User user, Model model) {
		System.out.println(user);
		model.addAttribute(user);
		return "success";
	}
}
