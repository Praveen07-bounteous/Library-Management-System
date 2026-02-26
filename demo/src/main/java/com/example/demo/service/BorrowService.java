package com.example.demo.service;


import com.example.demo.exception.BookNotAvailableException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.*;
import com.example.demo.dao.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public String borrow(Long bookId, Long memberId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Book already borrowed");
        }

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found"));

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setMember(member);
        record.setBorrowTime(LocalDateTime.now());

        book.setAvailable(false);

        borrowRecordRepository.save(record);
        bookRepository.save(book);

        return "Book borrowed successfully";
    }

    public String returnBook(Long bookId) {

        BorrowRecord record = borrowRecordRepository
                .findByBookIdAndReturnTimeIsNull(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found"));

        record.setReturnTime(LocalDateTime.now());

        Book book = record.getBook();
        book.setAvailable(true);

        borrowRecordRepository.save(record);
        bookRepository.save(book);

        return "Book returned successfully";
    }
}
