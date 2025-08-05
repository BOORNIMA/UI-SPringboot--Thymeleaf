package com.example.UIApi.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.UIApi.Service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String loginPage() {
        return "login"; 
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session) {

        List<Map<String, Object>> users = userService.fetchAllUsers();

        for (Map<String, Object> user : users) {
            String userUsername = (String) user.get("username");
            String userPassword = (String) user.get("password");
            System.out.println("Fetched users: " + users);


            if (username.equals(userUsername) && password.equals(userPassword)) {
                session.setAttribute("user", user); 
                return "redirect:/home";
            }
        }

        return "redirect:/?error=true";
    }
}
