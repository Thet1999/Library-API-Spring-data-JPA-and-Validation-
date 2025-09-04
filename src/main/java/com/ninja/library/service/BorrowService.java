package com.ninja.library.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ninja.library.entity.Book;
import com.ninja.library.entity.BorrowHistory;
import com.ninja.library.entity.BorrowRecordStatus;
import com.ninja.library.entity.Borrower;
import com.ninja.library.repository.BookRepository;
import com.ninja.library.repository.BorrowRepository;
import com.ninja.library.repository.BorrowerRepository;
import com.ninja.library.util.exception.ResourceNotFoundException;

@Service
public class BorrowService {

	private final BorrowRepository borrowRepository;
	private final BorrowerRepository borrowerRepository;
	private final BookRepository bookRepository;

	public BorrowService(BorrowRepository borrowHistoryRepository, BorrowerRepository borrowerRepository,
			BookRepository bookRepository) {
		this.borrowRepository = borrowHistoryRepository;
		this.borrowerRepository = borrowerRepository;
		this.bookRepository = bookRepository;
	}

	// Borrow a book
	public BorrowHistory borrowBook(int borrowerId, int bookId) {
		Borrower borrower = borrowerRepository.findById(borrowerId)
				.orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + borrowerId));

		Book book = bookRepository.findById(bookId)
				.orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));

		if (book.getAvailableCopies() <= 0) {
			throw new IllegalStateException("No copies available for this book");
		}

		// reduce available copies
		book.setAvailableCopies(book.getAvailableCopies() - 1);
		bookRepository.save(book);

		BorrowHistory history = new BorrowHistory();
		history.setBorrower(borrower);
		history.setBook(book);
		history.setBorrowDate(LocalDate.now());
		history.setBorrwoRecStatus(BorrowRecordStatus.BORROWED);

		return borrowRepository.save(history);
	}

	// Return a book
	public BorrowHistory returnBook(int borrowerId, int bookId) {
	    BorrowHistory history = borrowRepository
	        .findTopByBorrower_BorrowerIdAndBook_BookIdAndBorrowRecStatusOrderByHistoryIdAsc(
	                borrowerId, bookId, BorrowRecordStatus.BORROWED)
	        .orElseThrow(() -> new ResourceNotFoundException(
	                "No active borrow found for this borrower and book"));

	    history.setReturnDate(LocalDate.now());
	    history.setBorrwoRecStatus(BorrowRecordStatus.RETURNED);

	    Book book = history.getBook();
	    book.setAvailableCopies(book.getAvailableCopies() + 1);
	    bookRepository.save(book);

	    return borrowRepository.save(history);
	}



	// Delete borrow history by ID
	public void deleteHistory(int historyId) {
		BorrowHistory history = borrowRepository.findById(historyId)
				.orElseThrow(() -> new ResourceNotFoundException("Borrow history not found with id: " + historyId));

		// If not yet returned, restore available copies
		if (history.getBorrwoRecStatus() == BorrowRecordStatus.BORROWED) {
			Book book = history.getBook();
			book.setAvailableCopies(book.getAvailableCopies() + 1);
			bookRepository.save(book);
		}

		borrowRepository.delete(history);
	}

	// Get all histories
	public List<BorrowHistory> getAllHistories() {
		return borrowRepository.findAll();
	}

	// Get history by id
	public BorrowHistory getHistoryById(int id) {
		return borrowRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Borrow history not found with id: " + id));
	}

	// Get histories by borrower
	public List<BorrowHistory> getHistoriesByBorrower(int borrowerId) {
		return borrowRepository.findByBorrower_BorrowerId(borrowerId);
	}

	// Get histories by book
	public List<BorrowHistory> getHistoriesByBook(int bookId) {
		return borrowRepository.findByBook_BookId(bookId);
	}

	public List<BorrowHistory> getHistoriesByStatus(BorrowRecordStatus status) {
		return borrowRepository.findByBorrowRecStatus(status);
	}
}
