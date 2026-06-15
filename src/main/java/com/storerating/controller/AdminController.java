package com.storerating.controller;

import com.storerating.entity.User;
import com.storerating.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @GetMapping("/users")
    public List<User> getUsers() {

        return userService.getAllUsers();
    }
}