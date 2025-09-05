package com.example.LibraryManagement1.controller;

import com.example.LibraryManagement1.dto.BorrowDTO;
import com.example.LibraryManagement1.entity.Borrow;
import com.example.LibraryManagement1.repository.RegisterRepository;
import com.example.LibraryManagement1.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;


    @PostMapping("/AddBorrowDetails")
    public ResponseEntity<?> BorrowDetails(@RequestBody BorrowDTO borrowDTO) {
        borrowService.addBorrowDetails(borrowDTO);
        return ResponseEntity.ok("Borrow User Detail Insert");
    }

    @GetMapping("/getAllBorrowDetails")
    public List<Borrow> getAllBorrowDetails() {
        return borrowService.getAllBorrowDetails();
    }

    @PutMapping("/returnBook/{id}")
    public ResponseEntity<String> returnBook(@PathVariable Long id) {
        borrowService.returnBook(id);
        return ResponseEntity.ok("Book returned successfully!");
    }

}
