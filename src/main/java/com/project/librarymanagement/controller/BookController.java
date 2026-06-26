package com.project.librarymanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.librarymanagement.dto.ApiResponse;
import com.project.librarymanagement.entity.Book;
import com.project.librarymanagement.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Book>> addBook(@Valid @RequestBody Book book) {
        Book saved = bookService.addBook(book);
        ApiResponse<Book> response = ApiResponse.success(
                "Book added successfully with id " + saved.getId(), saved);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/booklist")
    public ResponseEntity<ApiResponse<List<Book>>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        ApiResponse<List<Book>> response = ApiResponse.success(
                "Fetched " + books.size() + " book(s)", books);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/fetch/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(book -> ResponseEntity.ok(
                        ApiResponse.success("Book fetched successfully", book)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.failure("Book not found with id " + id)));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(@PathVariable Long id, @Valid @RequestBody Book book) {
        Book updated = bookService.updateBook(id, book);
        ApiResponse<Book> response = ApiResponse.success(
                "Book updated successfully with id " + updated.getId(), updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        ApiResponse<Void> response = ApiResponse.success(
                "Book deleted successfully with id " + id, null);
        return ResponseEntity.ok(response);
    }
}