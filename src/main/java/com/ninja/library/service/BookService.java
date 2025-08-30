package com.ninja.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ninja.library.entity.Book;
import com.ninja.library.exception.ResourceNotFoundException;
import com.ninja.library.repository.BookRepository;

@Service
public class BookService {

	private final BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	public Book getBook(int id) {
		return bookRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
	}

	public List<Book> saveBooks(List<Book> books) {
		return bookRepository.saveAll(books);
	}

	public void deleteBook(int id) {
		Book book = bookRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
		bookRepository.delete(book);
	}

	public Book updateBook(int id, Book updatedBook) {

		Book existingBook = getBook(id);

		if (updatedBook.getTitle() != null && !updatedBook.getTitle().isBlank()) {
			existingBook.setTitle(updatedBook.getTitle());
		}

		if (updatedBook.getAuthor() != null && !updatedBook.getAuthor().isBlank()) {
			existingBook.setAuthor(updatedBook.getAuthor());
		}

		existingBook.setAvailableCopies(updatedBook.getAvailableCopies());

		return bookRepository.save(existingBook);
	}

}
