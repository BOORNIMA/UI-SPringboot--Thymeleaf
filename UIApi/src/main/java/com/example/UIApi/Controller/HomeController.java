package com.example.UIApi.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	
	@GetMapping("/home")
	public String home(HttpSession session) {
	    if (session.getAttribute("user") == null) {
	        return "redirect:/?error=unauthorized";
	    }
	    return "home"; 
	}
	

}
