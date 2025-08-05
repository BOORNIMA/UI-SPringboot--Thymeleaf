package com.example.UIApi.Controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.UIApi.Entity.User;



@Controller
public class InputController {
	 private List<User> users = new ArrayList<>();
	    private int nextId = 1;

	    @GetMapping("/input")
	    public String inputForm(Model model) {
	        model.addAttribute("user", new User());
	        model.addAttribute("users", users);
	        return "input";
	    }

	    @PostMapping("/input")
	    public String addUser(@ModelAttribute User user) {
	        if (user.getId() == 0) { // New user
	            user.setId(nextId++);
	            users.add(user);
	        } else { // Edit existing user
	            for (int i = 0; i < users.size(); i++) {
	                if (users.get(i).getId() == user.getId()) {
	                    users.set(i, user);
	                    break;
	                }
	            }
	        }
	        return "redirect:/input";
	    }

	    @GetMapping("/input/edit/{id}")
	    public String editUser(@PathVariable int id, Model model) {
	        for (User u : users) {
	            if (u.getId() == id) {
	                model.addAttribute("user", u);
	                break;
	            }
	        }
	        model.addAttribute("users", users);
	        return "input";
	    }

	    @GetMapping("/input/delete/{id}")
	    public String deleteUser(@PathVariable int id) {
	        Iterator<User> iterator = users.iterator();
	        while (iterator.hasNext()) {
	            if (iterator.next().getId() == id) {
	                iterator.remove();
	                break;
	            }
	        }
	        return "redirect:/input";
	    }

}
