package com.example.clientsservice.ui.controllers;

import com.example.clientsservice.models.Client;
import com.example.clientsservice.models.User;
import com.example.clientsservice.services.data.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class UsersController {
    @Autowired
    private UserService userService;
    @GetMapping("/users")
    String load(Model model){
        List<User> list = userService.findAll();
        model.addAttribute("users", list);
        return "users"; // загружаем страницу
    }
    @GetMapping ("/userUpdate")
    String userUpdate (@ModelAttribute User user){
        User temp = userService.findById(user.getId());
        temp.setRole(user.getRole());
        temp.setStatus(user.getStatus());
        userService.save(temp);
        return "redirect:/users";
    }
}
