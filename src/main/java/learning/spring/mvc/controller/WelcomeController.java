package learning.spring.mvc.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api1")
public class WelcomeController {

	@GetMapping("/")
	public String hello() {
		System.out.println("Welcome Controller.hello()");
		return "index11";
	}
	
	@GetMapping("/home")
	public String home() {
		System.out.println("Welcome Controller.home()");
		return "home";
	}
	
	@GetMapping("/admin")
	public String admin() {
		System.out.println("Welcome Controller.admin()");
		return "redirect:/api1/home";
	}
}

