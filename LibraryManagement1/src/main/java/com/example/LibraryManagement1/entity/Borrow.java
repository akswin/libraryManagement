package com.example.LibraryManagement1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "borrowDetails")
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="user_id")
    @JsonIgnore
    private Registration user;

    @ManyToOne
    @JoinColumn(name="book_id")
    @JsonIgnore
    private Books book;
//hgjhgjgjhgjhg

    private LocalDate borrowDate;
    private LocalDate returnDate;

    private boolean isReturned;

}
