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
import com.ninja.library.dto.BorrowRequestDto;
import com.ninja.library.entity.BorrowHistory;
import com.ninja.library.entity.BorrowRecordStatus;
import com.ninja.library.service.BorrowService;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

	private final BorrowService borrowService;

	public BorrowController(BorrowService borrowService) {
		this.borrowService = borrowService;
	}

	// Borrow a book
	@PostMapping("/book")
	public ResponseEntity<ApiResponse<BorrowHistory>> borrowBook(@RequestBody BorrowRequestDto borrowRequestDto) {

		BorrowHistory history = borrowService.borrowBook(borrowRequestDto.getBorrowerId(),
				borrowRequestDto.getBookId());
		return ResponseEntity.ok(new ApiResponse<>("Book borrowed successfully", history));
	}

	// Return a book
	@PutMapping("/return")
	public ResponseEntity<ApiResponse<BorrowHistory>> returnBook(@RequestBody BorrowRequestDto request) {
		BorrowHistory history = borrowService.returnBook(request.getBorrowerId(), request.getBookId());
		return ResponseEntity.ok(new ApiResponse<>("Book returned successfully", history));
	}

	// Get all borrow histories
	@GetMapping("/history")
	public ResponseEntity<ApiResponse<List<BorrowHistory>>> getAllHistories() {
		List<BorrowHistory> histories = borrowService.getAllHistories();
		return ResponseEntity
				.ok(new ApiResponse<>("" + histories.size() + " Borrow history retrieved successfully", histories));
	}

	// Get history by ID
	@GetMapping("/history/{id}")
	public ResponseEntity<ApiResponse<BorrowHistory>> getHistoryById(@PathVariable int id) {
		BorrowHistory history = borrowService.getHistoryById(id);
		return ResponseEntity.ok(new ApiResponse<>("Borrow history retrieved successfully", history));
	}

	// Get borrower’s history
	@GetMapping("/history/borrower/{borrowerId}")
	public ResponseEntity<ApiResponse<List<BorrowHistory>>> getHistoryByBorrower(@PathVariable int borrowerId) {
		List<BorrowHistory> histories = borrowService.getHistoriesByBorrower(borrowerId);
		return ResponseEntity.ok(new ApiResponse<>("Borrower history retrieved successfully", histories));
	}

	// Get book’s history
	@GetMapping("/history/book/{bookId}")
	public ResponseEntity<ApiResponse<List<BorrowHistory>>> getHistoryByBook(@PathVariable int bookId) {
		List<BorrowHistory> histories = borrowService.getHistoriesByBook(bookId);
		return ResponseEntity.ok(new ApiResponse<>("Book history retrieved successfully", histories));
	}

	// Get histories by status
	@GetMapping("/history/status/{status}")
	public ResponseEntity<ApiResponse<List<BorrowHistory>>> getHistoriesByStatus(@PathVariable String status) {
		try {
			BorrowRecordStatus recordStatus = BorrowRecordStatus.valueOf(status.toUpperCase());
			List<BorrowHistory> histories = borrowService.getHistoriesByStatus(recordStatus);

			return ResponseEntity.ok(new ApiResponse<>(
					histories.size() + " Borrow histories with status " + recordStatus + " retrieved successfully",
					histories));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(new ApiResponse<>("Invalid borrow status: " + status, null));
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteBorrowHistory(@PathVariable int id) {
		borrowService.deleteHistory(id);
		return ResponseEntity.ok(new ApiResponse<>("Borrower history id " + id + " deleted successfully", null));

	}
}
