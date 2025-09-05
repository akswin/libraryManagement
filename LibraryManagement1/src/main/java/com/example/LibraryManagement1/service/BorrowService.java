package com.example.LibraryManagement1.service;

import com.example.LibraryManagement1.dto.BorrowDTO;
import com.example.LibraryManagement1.entity.Books;
import com.example.LibraryManagement1.entity.Borrow;
import com.example.LibraryManagement1.entity.Registration;
import com.example.LibraryManagement1.mapper.BorrowMapper;
import com.example.LibraryManagement1.repository.BookRepository;
import com.example.LibraryManagement1.repository.BorrowRepository;
import com.example.LibraryManagement1.repository.RegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BorrowService {

    @Autowired
    private BorrowMapper borrowMapper;
    @Autowired
    private BorrowRepository borrowRepository;
    @Autowired
    private RegisterRepository registerRepo;
    @Autowired
    private BookRepository bookRepo;

    public BorrowDTO addBorrowDetails(BorrowDTO borrows) {
        Registration register = registerRepo.findById(borrows.getUserId()).orElse(null);
        if(register == null) {
            throw new RuntimeException("User not found");
        }
        Books book = bookRepo.findById(borrows.getBookId()).orElse(null);
        if(book == null) {
            throw new RuntimeException("Book not found");
        }

        Borrow borrow = borrowMapper.toEntity(borrows, register, book);
        return borrowMapper.toDto(borrowRepository.save(borrow));

    }

    public List<Borrow> getAllBorrowDetails() {
        return borrowRepository.findAll();
    }


    public BorrowDTO returnBook(Long borrowId) {
        Borrow borrow = borrowRepository.findById(borrowId)
                .orElseThrow(() -> new RuntimeException("Borrow record not found"));

        borrow.setReturned(true);
        borrow.setReturnDate(LocalDate.now());
        borrowRepository.save(borrow);

        return borrowMapper.toDto(borrow);
    }
}
