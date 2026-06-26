package com.project.librarymanagement.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.librarymanagement.entity.Member;

public interface MemberRepository extends JpaRepository<Member,Long>{
	Optional<Member> findByEmail(String isbn);

}