package com.example.LibraryManagement1.controller;

import com.example.LibraryManagement1.dto.LoginDTo;
import com.example.LibraryManagement1.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody LoginDTo loginDto) {
        if(loginService.userLogin(loginDto)){
            return ResponseEntity.status(200).body("login successful");
        }
        return ResponseEntity.status(401).body("user not found or password is incorrect");
    }
}
