package com.felix.controller;

import com.felix.model.User;
import com.felix.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/")
public class UserController {

    @Autowired
   private UserService userService;

    @PostMapping("users")
    public User create(@RequestBody User user){
        return userService.create(user);
    }

    @GetMapping("users")
    public List<User> findAll(){
        return userService.findAll();
    }

    @GetMapping("users/{id}")
    public User findById(@PathVariable Long id){
       return userService.findById(id);
    }
}
