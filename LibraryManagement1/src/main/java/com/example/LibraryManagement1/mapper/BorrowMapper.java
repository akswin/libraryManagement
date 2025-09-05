package com.example.LibraryManagement1.mapper;

import com.example.LibraryManagement1.dto.BorrowDTO;
import com.example.LibraryManagement1.entity.Books;
import com.example.LibraryManagement1.entity.Borrow;
import com.example.LibraryManagement1.entity.Registration;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class BorrowMapper {

    public Borrow toEntity(BorrowDTO borrowDTO, Registration user, Books book) {
        Borrow borrow = new Borrow();
        borrow.setUser(user);
        borrow.setBook(book);
        borrow.setBorrowDate(LocalDate.now());
        borrow.setReturnDate(null);
        borrow.setReturned(false);
        return borrow;
    }

    public BorrowDTO toDto(Borrow borrow) {

        BorrowDTO borrowDTO = new BorrowDTO();
        borrowDTO.setUserId(borrow.getUser().getId());
        borrowDTO.setBookId(borrow.getBook().getId());
        borrowDTO.setBorrowDate(borrow.getBorrowDate());



//        borrowDTO.setReturnDate(borrow.getReturnDate());
//        borrowDTO.setReturned(borrow.isReturned());

        return borrowDTO;
    }
}
