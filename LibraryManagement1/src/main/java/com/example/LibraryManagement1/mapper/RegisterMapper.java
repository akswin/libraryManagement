package com.example.LibraryManagement1.mapper;

import com.example.LibraryManagement1.dto.RegisterDTO;
import com.example.LibraryManagement1.entity.Registration;
import org.springframework.stereotype.Component;

@Component
public class RegisterMapper {

    public Registration toEntity(RegisterDTO dto) {

        Registration reg = new Registration();
        reg.setUserName(dto.getUserName());
        reg.setEmail(dto.getEmail());
        reg.setPhoneNumber(dto.getPhoneNumber());
        reg.setPassword(dto.getPassword());
        reg.setConfirmPassword(dto.getConfirmPassword());
        reg.setStatus(true);
        reg.setType("Admin");

        return reg;
    }


    public RegisterDTO toDTO(Registration reg) {

        RegisterDTO dto = new RegisterDTO();
        dto.setUserName(reg.getUserName());
        dto.setEmail(reg.getEmail());
        dto.setPhoneNumber(reg.getPhoneNumber());
        dto.setPassword(reg.getPassword());
        dto.setConfirmPassword(reg.getConfirmPassword());

        return dto;
    }

}
