package com.example.demo.controller;


import com.example.demo.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping("/borrow")
    public ResponseEntity<String> borrow(@RequestParam Long bookId,
                                         @RequestParam Long memberId) {
        return ResponseEntity.ok(borrowService.borrow(bookId, memberId));
    }

    @PostMapping("/return")
    public ResponseEntity<String> returnBook(@RequestParam Long bookId) {
        return ResponseEntity.ok(borrowService.returnBook(bookId));
    }
}
