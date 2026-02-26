package com.example.demo.dao;

import com.example.demo.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    Optional<BorrowRecord> findByBookIdAndReturnTimeIsNull(Long bookId);
}
