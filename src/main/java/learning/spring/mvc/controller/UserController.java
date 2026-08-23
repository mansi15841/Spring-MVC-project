package learning.spring.mvc.controller;

import java.lang.ProcessBuilder.Redirect;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jdk.jfr.Registered;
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
	public String registerUserByModelAttribute(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
		userService.addUser(user);
		System.out.println(user);
		redirectAttributes.addFlashAttribute("success Message", "Registered Successfully!");
		return "redirect:/login";
	}
}
