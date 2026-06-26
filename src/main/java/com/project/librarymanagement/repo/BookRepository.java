package com.project.librarymanagement.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.librarymanagement.entity.Book;

public interface BookRepository extends JpaRepository<Book,Long>{
	Optional<Book> findByIsbn(String isbn);

}