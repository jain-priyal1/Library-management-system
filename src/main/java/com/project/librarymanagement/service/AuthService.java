package com.project.librarymanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.librarymanagement.dto.LoginRequest;
import com.project.librarymanagement.dto.LoginResponse;
import com.project.librarymanagement.entity.Member;
import com.project.librarymanagement.repo.MemberRepository;
import com.project.librarymanagement.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        Member member = memberRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), member.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(member.getEmail(), member.getRole().name());

        return new LoginResponse(token, member.getEmail(), member.getRole().name());
    }
}