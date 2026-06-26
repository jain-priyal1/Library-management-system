package com.project.librarymanagement.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.librarymanagement.entity.BorrowRecord;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByMemberId(Long memberId);
    List<BorrowRecord> findByReturnDateIsNull();
    List<BorrowRecord> findByReturnDateIsNullAndDueDateBefore(LocalDate date);
}