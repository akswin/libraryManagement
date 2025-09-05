package com.example.LibraryManagement1.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {

    @NotBlank(message = "Enter the book title")
    private String bookTitle;
    @NotBlank(message = "Enter the author's name")
    private String author;
    @NotBlank(message = "Enter the book's publication year")
    private Integer publicationYear;


}
