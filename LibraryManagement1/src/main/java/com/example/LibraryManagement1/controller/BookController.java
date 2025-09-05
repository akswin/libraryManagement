package com.example.LibraryManagement1.controller;

import com.example.LibraryManagement1.dto.BookDTO;
import com.example.LibraryManagement1.entity.Books;
import com.example.LibraryManagement1.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/ViewBooks")
    public List<Books> viewBooks() {
        return bookService.viewBooks();
    }

    @GetMapping("/searchBookAuthor")
    public List<Books> searchBook(@RequestParam String author) {
        return bookService.searchBook(author);
    }

    @GetMapping("/searchBookTitle")
    public List<Books> searchBookTitle(@RequestParam String bookTitle) {
        return bookService.searchBookTitle(bookTitle);
    }

    @PostMapping("/addBook")
    public ResponseEntity<String> addBook(@RequestBody BookDTO books) {
        bookService.addBook(books);
        return ResponseEntity.ok("Book added successfully!");
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            return ResponseEntity.ok("Book deleted successfully!");
        }catch (Exception e) {
            return ResponseEntity.ok(e.getMessage());
        }

    }


}
