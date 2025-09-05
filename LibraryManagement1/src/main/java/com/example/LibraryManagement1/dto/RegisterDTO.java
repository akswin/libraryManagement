package com.example.LibraryManagement1.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.Validated;

import javax.swing.plaf.PanelUI;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDTO {

    private String userName;
    private String password;
    private String confirmPassword;
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    private String phoneNumber;

}
