package com.project.librarymanagement.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.librarymanagement.dto.ApiResponse;
import com.project.librarymanagement.entity.BorrowRecord;
import com.project.librarymanagement.service.BorrowRecordService;

@RestController
@RequestMapping("/borrow-records")
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowService;

    @PostMapping("/borrow")
    public ResponseEntity<ApiResponse<BorrowRecord>> borrowBook(@RequestBody Map<String, Long> request) {
        Long bookId = request.get("bookId");
        Long memberId = request.get("memberId");
        BorrowRecord record = borrowService.borrowBook(bookId, memberId);
        ApiResponse<BorrowRecord> response = ApiResponse.success(
                "Book borrowed successfully, record id " + record.getId(), record);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/return/{id}")
    public ResponseEntity<ApiResponse<BorrowRecord>> returnBook(@PathVariable Long id) {
        BorrowRecord record = borrowService.returnBook(id);
        ApiResponse<BorrowRecord> response = ApiResponse.success(
                "Book returned successfully for record id " + id, record);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> getOverdueRecords() {
        List<BorrowRecord> records = borrowService.getOverdueRecords();
        ApiResponse<List<BorrowRecord>> response = ApiResponse.success(
                "Fetched " + records.size() + " overdue record(s)", records);
        return ResponseEntity.ok(response);
    }
}