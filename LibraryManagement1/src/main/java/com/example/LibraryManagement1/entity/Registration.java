package com.example.LibraryManagement1.entity;

import com.example.LibraryManagement1.dto.RegisterDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "AdminUserRegister")
@AllArgsConstructor
@NoArgsConstructor

public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String email;
    private String phoneNumber;
    private String password;
    private String confirmPassword;

    private boolean status;
    private String type;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Borrow> borrows;

    }
