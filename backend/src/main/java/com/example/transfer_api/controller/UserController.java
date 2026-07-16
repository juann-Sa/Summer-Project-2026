package com.example.transfer_api.controller;

import com.example.transfer_api.model.User;
import com.example.transfer_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/users")
@CrossOrigin //Allows React frontend to talk to the backend
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getallUsers(){
        return userRepository.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        return userRepository.save(user);
    }
    
}
