package com.ninja.library.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ninja.library.dto.ApiResponse;
import com.ninja.library.entity.Book;
import com.ninja.library.entity.BorrowHistory;
import com.ninja.library.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

	private final BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<Book>>> getAllBooks() {
		List<Book> books = bookService.getAllBooks() ;
		return ResponseEntity.ok(new ApiResponse<>(""+ books.size() + " Books retrieved successfully", books));
	
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Book>> getBook(@PathVariable int id) {
		Book book = bookService.getBook(id);
		ApiResponse<Book> response = new ApiResponse<>("Book retrieved successfully", book);
		return ResponseEntity.ok(response);
	}

	@PostMapping
	public ResponseEntity<ApiResponse<List<Book>>> saveBooks(@Valid @RequestBody List<Book> bookList) {
	    List<Book> savedBooks = bookService.saveBooks(bookList);
	    return ResponseEntity.ok(new ApiResponse<>("Books saved successfully", savedBooks));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<Book>> updateBook(
	        @PathVariable int id,
	        @RequestBody Book book) {
	    
	    Book updatedBook = bookService.updateBook(id, book);
	    return ResponseEntity.ok(new ApiResponse<>("Book updated successfully", updatedBook));
	}


	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable int id) {
	    bookService.deleteBook(id);
	    return ResponseEntity.ok(new ApiResponse<>("Book id "+ id +" deleted successfully", null));
	}

}
