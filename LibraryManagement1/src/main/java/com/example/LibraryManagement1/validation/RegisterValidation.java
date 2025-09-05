package com.example.LibraryManagement1.validation;

import com.example.LibraryManagement1.dto.RegisterDTO;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
public class RegisterValidation {

    public void validate(RegisterDTO dto) throws Exception{

        if(dto.getUserName()==null || dto.getUserName().isBlank() || dto.getUserName().length()<3){
            throw new IllegalArgumentException("Username required");
        }
        if(dto.getEmail()==null || !dto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$") || !dto.getEmail().contains("@gmail.com")){
            throw new IllegalArgumentException("Invalid Email");
        }
        if(dto.getPassword()==null || dto.getPassword().length()<7){
            throw new IllegalArgumentException("the password must be above 7 characters");
        }
        if(!dto.getPassword().equals(dto.getConfirmPassword())){
            throw new IllegalArgumentException("Password Not match");
        }
        if(!dto.getPassword().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$")){
            throw new IllegalArgumentException("Password must contain one uppercase, one lowercase, one number, and one special character");
        }
        if(dto.getPhoneNumber()==null || dto.getPhoneNumber().length()!=10 ||!dto.getPhoneNumber().matches("[0-9]+")){
            throw new IllegalArgumentException("Invalid Phone Number");
        }
    }



}
