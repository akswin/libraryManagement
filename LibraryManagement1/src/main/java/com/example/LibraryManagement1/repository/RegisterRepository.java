package com.example.LibraryManagement1.repository;

import com.example.LibraryManagement1.dto.LoginDTo;
import com.example.LibraryManagement1.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegisterRepository extends JpaRepository<Registration, Long> {
    public Registration findByuserName(String userName);
}
