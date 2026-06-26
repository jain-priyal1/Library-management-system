package com.project.librarymanagement.controller;

import java.util.List;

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
import com.project.librarymanagement.entity.Member;
import com.project.librarymanagement.service.BorrowRecordService;
import com.project.librarymanagement.service.MemberService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @Autowired
    private BorrowRecordService borrowRecordService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Member>> registerMember(@Valid @RequestBody Member member) {
        Member saved = memberService.registerMember(member);
        ApiResponse<Member> response = ApiResponse.success(
                "Member registered successfully with id " + saved.getId(), saved);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/memberlist")
    public ResponseEntity<ApiResponse<List<Member>>> getAllMembers() {
        List<Member> members = memberService.getAllMembers();
        ApiResponse<List<Member>> response = ApiResponse.success(
                "Fetched members list successfully", members);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/fetchmember/{id}")
    public ResponseEntity<ApiResponse<Member>> getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id)
                .map(member -> ResponseEntity.ok(
                        ApiResponse.success("Member fetched successfully", member)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.failure("Member not found with id " + id)));
    }

    @GetMapping("/borrowhistory/{id}")
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> getMemberBorrowHistory(@PathVariable Long id) {
        List<BorrowRecord> records = borrowRecordService.getMemberHistory(id);
        ApiResponse<List<BorrowRecord>> response = ApiResponse.success(
                "Fetched " + records.size() + " borrow record(s) for member " + id, records);
        return ResponseEntity.ok(response);
    }
}