package com.example.LibraryManagement1.repository;

import com.example.LibraryManagement1.entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Books, Long> {
    List<Books>findByAuthorContainingIgnoreCase(String author);
    List<Books> findByBookTitleContainingIgnoreCase(String bookTitle);
}
