package learning.spring.mvc.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WelcomeController {

	@RequestMapping("/")
	public String hello() {
		System.out.println("Welcome Controller.hello()");
		return "index11.jsp";
	}
	
	@RequestMapping("/home")
	public String home() {
		System.out.println("Welcome Controller.home()");
		return "home.jsp";
	}
	
	@RequestMapping("/admin")
	public String admin() {
		System.out.println("Welcome Controller.admin()");
		return "redirect:/home";
	}
}

