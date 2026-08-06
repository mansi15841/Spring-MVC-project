package learning.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api2")
public class WelcomeController2 {
	
	@RequestMapping("/")
	public String hello() {
		System.out.println("Welcome Controller.hello()");
		return "index11";
	}
	
	@RequestMapping("/home")
	public String home() {
		System.out.println("Welcome Controller.home()");
		return "home";
	}
	
	@RequestMapping("/admin")
	public String admin() {
		System.out.println("Welcome Controller.admin()");
		return "admin";
	}
}
