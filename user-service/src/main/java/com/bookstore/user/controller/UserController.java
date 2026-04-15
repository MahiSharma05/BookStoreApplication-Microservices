package com.bookstore.user.controller;
import com.bookstore.user.dto.LoginRequestDTO;
import com.bookstore.user.dto.UserRequestDTO;
import com.bookstore.user.dto.UserResponseDTO;
import com.bookstore.user.model.User;
import com.bookstore.user.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    // Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Register API
    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody UserRequestDTO dto) {
        return userService.registerUser(dto);
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO dto) {
    	return userService.login(dto);
    }
    
    @GetMapping("/admin/test")
    public String adminTest() {
    	return "Admin API working";
    }
}