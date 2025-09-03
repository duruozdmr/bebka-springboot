package com.duru.bebka_spring.controller;


import com.duru.bebka_spring.dto.request.UserRequest;
import com.duru.bebka_spring.dto.response.UserResponse;
import com.duru.bebka_spring.model.User;
import com.duru.bebka_spring.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor


public class UserController {
    private final UserService userService;


    @PostMapping("/create")
    public UserResponse createUser(@RequestBody UserRequest request){

        return userService.createUser(request);
    }

    @GetMapping
    public List<User> getAllStudents(){
        return userService.getAllusers();
    }
}
