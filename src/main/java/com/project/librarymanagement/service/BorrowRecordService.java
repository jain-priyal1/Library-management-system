package com.project.librarymanagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.librarymanagement.entity.Book;
import com.project.librarymanagement.entity.BorrowRecord;
import com.project.librarymanagement.entity.Member;
import com.project.librarymanagement.repo.BookRepository;
import com.project.librarymanagement.repo.BorrowRecordRepository;
import com.project.librarymanagement.repo.MemberRepository;

@Service
public class BorrowRecordService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    public BorrowRecord borrowBook(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available for this book");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setMember(member);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));

        return borrowRecordRepository.save(record);
    }

    public BorrowRecord returnBook(Long borrowRecordId) {
        BorrowRecord record = borrowRecordRepository.findById(borrowRecordId)
                .orElseThrow(() -> new RuntimeException("Borrow record not found"));

        if (record.getReturnDate() != null) {
            throw new RuntimeException("This book has already been returned");
        }

        record.setReturnDate(LocalDate.now());

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return borrowRecordRepository.save(record);
    }

    public List<BorrowRecord> getCurrentlyBorrowed() {
        return borrowRecordRepository.findByReturnDateIsNull();
    }

    public List<BorrowRecord> getMemberHistory(Long memberId) {
        return borrowRecordRepository.findByMemberId(memberId);
    }
    
    public List<BorrowRecord> getOverdueRecords() {
        return borrowRecordRepository.findByReturnDateIsNullAndDueDateBefore(LocalDate.now());
    }
}