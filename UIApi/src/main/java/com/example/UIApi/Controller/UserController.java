package com.example.UIApi.Controller;

import java.util.List;
import java.util.Map;
import org.springframework.ui.Model;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;


@Controller
public class UserController {
	@GetMapping("/users")
    public String showUserList(Model model) {
		System.out.println("hi");
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Map> response = restTemplate.getForEntity("https://dummyjson.com/users", Map.class);
        List<Map<String, Object>> users = (List<Map<String, Object>>) response.getBody().get("users");

        model.addAttribute("users", users);
        return "user-list"; 
    }

}
