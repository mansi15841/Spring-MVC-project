package learning.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/electronics")
public class Electronics {
	
	@RequestMapping(value = {"/smartphones", "/mobiles"}, method = RequestMethod.GET)
	public String smartphones() {
		System.out.println("Electronics.smartphones()");
		return "smartphones";
	}
	
	@RequestMapping("/laptop")
	public String laptop() {
		System.out.println("Eletronics.laptop()");
		return "laptop";
	}
	
	@RequestMapping(value = {"/earphones","/earbuds"})
	public String earphones() {
		System.out.println("Electronics.earphones()");
		return "earphones";
	}
}
