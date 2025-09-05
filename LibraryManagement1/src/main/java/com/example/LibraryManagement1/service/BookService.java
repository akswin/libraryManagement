package com.example.LibraryManagement1.service;

import com.example.LibraryManagement1.dto.BookDTO;
import com.example.LibraryManagement1.entity.Books;
import com.example.LibraryManagement1.mapper.BookMapper;
import com.example.LibraryManagement1.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private BookMapper bookMapper;

    public List<Books> viewBooks() {
        return bookRepo.findAll();
    }

    public List<Books> searchBook(String author) {
        return bookRepo.findByAuthorContainingIgnoreCase(author);
    }

    public List<Books> searchBookTitle(String bookTitle) {
        return bookRepo.findByBookTitleContainingIgnoreCase(bookTitle);
    }


    public BookDTO addBook(BookDTO books) {
        Books entity = bookMapper.bookDtoToBook(books);
        return bookMapper.bookToBookDto(bookRepo.save(entity));

    }

    public void deleteBook(Long id) {
        Books ExistBook = bookRepo.findById(id).orElse(null);
        if (ExistBook != null) {
            bookRepo.deleteById(ExistBook.getId());
        } else {
            throw new RuntimeException("Book not found with this id: " + id);
        }
    }
}
