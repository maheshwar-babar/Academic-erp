package com.academicerp.fee.controller;

import com.academicerp.fee.dto.UserResponse;
import com.academicerp.fee.service.UserService;
import java.security.Principal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/api/me")
    public UserResponse me(Principal principal) {
        return userService.currentUser(principal.getName());
    }
}
