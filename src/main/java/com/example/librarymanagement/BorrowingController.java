
package com.example.librarymanagement;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrowings")
public class BorrowingController {

    private final BorrowingService borrowingService;

    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }

    @PostMapping("/borrow/{userId}/{bookId}")
    public ResponseEntity<Borrowing> borrowBook(
            @PathVariable Long userId,
            @PathVariable Long bookId) {

        return ResponseEntity.ok(
                borrowingService.borrowBook(userId, bookId));
    }

    @PutMapping("/return/{borrowingId}")
    public ResponseEntity<Borrowing> returnBook(
            @PathVariable Long borrowingId) {

        return ResponseEntity.ok(
                borrowingService.returnBook(borrowingId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Borrowing>> getUserBorrowings(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                borrowingService.getUserBorrowings(userId));
    }
}
