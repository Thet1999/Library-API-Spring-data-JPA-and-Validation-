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
import com.ninja.library.entity.Borrower;
import com.ninja.library.service.BorrowerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {

	private final BorrowerService borrowerService;

	public BorrowerController(BorrowerService borrowerService) {
		this.borrowerService = borrowerService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<Borrower>>> getAllBorrowers() {
		List<Borrower> borrowers = borrowerService.getAllBorrowers();
		return ResponseEntity.ok(new ApiResponse<>(""+ borrowers.size() + " Borrowers retrieved successfully ", borrowers));
	
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Borrower>> getBorrower(@PathVariable int id) {
		Borrower borrower = borrowerService.getBorrower(id);
		return ResponseEntity.ok(new ApiResponse<>("Borrower retrieved successfully", borrower));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<List<Borrower>>> saveBorrowers(@Valid @RequestBody List<Borrower> borrowerList) {
		List<Borrower> savedBorrowers = borrowerService.saveBorrowers(borrowerList);
		return ResponseEntity.ok(new ApiResponse<>("Borrowers saved successfully", savedBorrowers));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<Borrower>> updateBorrower(@PathVariable int id, @RequestBody Borrower borrower) {

		Borrower updatedBorrower = borrowerService.updateBorrower(id, borrower);
		return ResponseEntity.ok(new ApiResponse<>("Borrower updated successfully", updatedBorrower));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteBorrower(@PathVariable int id) {
		borrowerService.deleteBorrower(id);
		return ResponseEntity.ok(new ApiResponse<>("Borrower id " + id + " deleted successfully", null));
	}
}