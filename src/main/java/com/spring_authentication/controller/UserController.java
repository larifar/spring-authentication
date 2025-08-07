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

    @PostMapping
    public String saveUser(@RequestBody AppUser user){
        AppUser appUser = userService.save(user);
        return "Salvo com sucesso: " + appUser.getUsername();
    }

    @GetMapping
    public String saveUser(){
        return "Oi";
    }
}
