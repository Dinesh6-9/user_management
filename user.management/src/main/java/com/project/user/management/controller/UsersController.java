package com.project.user.management.controller;

import org.springframework.web.bind.annotation.*;
import com.project.user.management.dto.UsersRequestDto;
import com.project.user.management.dto.UsersResponseDto;
import com.project.user.management.entity.Users;
import com.project.user.management.service.UsersService;

import java.util.List;

@RestController
public class UsersController {

    private final UsersService service;

    public UsersController(UsersService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody UsersRequestDto user) {
        return service.register(user);
    }

    @GetMapping("/searchUser/{id}")
    public UsersResponseDto searchUser(@PathVariable Long id) {
        return service.searchUser(id);
    }

    @GetMapping("/viewAllUsers")
    public List<UsersResponseDto> viewAllUsers() {
        return service.viewAllUsers();
    }

    @PutMapping("/updateUser")
    public String updateUser(@RequestBody Users user) {
        return service.updateUser(user);
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}