package com.example.LibraryManagement1.service;

import com.example.LibraryManagement1.dto.LoginDTo;
import com.example.LibraryManagement1.entity.Registration;
import com.example.LibraryManagement1.repository.RegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    private RegisterRepository repository;

    public boolean userLogin(LoginDTo loginDto) {
        Registration registeruser = repository.findByuserName(loginDto.getUsername());

        if(registeruser != null &&  loginDto.getPassword().equals(registeruser.getPassword())) {
            return true;
        }
        return false;
    }
}
