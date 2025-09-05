package com.example.LibraryManagement1.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowDTO {

    @NotBlank(message = "user Id Must")
    private Long userId;
    @NotBlank(message = "book Id Must")
    private Long bookId;
    @NotBlank(message = "please enter Borrow Date")
    private LocalDate borrowDate;



}
