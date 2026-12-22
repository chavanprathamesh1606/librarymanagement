
package com.example.librarymanagement;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {

    List<Borrowing> findByUserId(Long userId);

    boolean existsByUserIdAndBookIdAndReturnedFalse(Long userId, Long bookId);
}
