package com.example.LibraryManagement1.mapper;

import com.example.LibraryManagement1.dto.BookDTO;
import com.example.LibraryManagement1.entity.Books;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookDTO bookToBookDto(Books book) {

        BookDTO bookDTO = new BookDTO();
        bookDTO.setBookTitle(book.getBookTitle());
        bookDTO.setAuthor(book.getAuthor());
        bookDTO.setPublicationYear(book.getPublicationYear());

        return bookDTO;
    }

    public Books bookDtoToBook(BookDTO bookDTO) {
        Books books = new Books();

        books.setBookTitle(bookDTO.getBookTitle());
        books.setAuthor(bookDTO.getAuthor());
        books.setPublicationYear(bookDTO.getPublicationYear());

        return books;
    }




}
