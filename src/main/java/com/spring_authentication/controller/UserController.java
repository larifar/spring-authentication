package com.spring_authentication.controller;

import com.spring_authentication.model.AppUser;
import com.spring_authentication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public AppUser saveUser(@RequestBody AppUser user){
        return userService.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody AppUser user){
        return userService.login(user);
    }

    @GetMapping
    public String getUser(){
        return "Oi";
    }
}
