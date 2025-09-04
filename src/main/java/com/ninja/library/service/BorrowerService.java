package com.ninja.library.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ninja.library.entity.Borrower;
import com.ninja.library.repository.BorrowerRepository;
import com.ninja.library.util.exception.ResourceNotFoundException;

@Service
public class BorrowerService {

	private final BorrowerRepository borrowerRepository;

	public BorrowerService(BorrowerRepository borrowerRepository) {
		this.borrowerRepository = borrowerRepository;
	}

	public List<Borrower> getAllBorrowers() {
		return borrowerRepository.findAll();
	}

	public Borrower getBorrower(int id) {
		return borrowerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + id));
	}

	public List<Borrower> saveBorrowers(List<Borrower> borrowers) {
	    List<Borrower> savedBorrowers = new ArrayList<>();

	    for (Borrower borrower : borrowers) {
	        // Check if email already exists
	        boolean exists = borrowerRepository.existsByEmail(borrower.getEmail());
	        if (!exists) {
	            savedBorrowers.add(borrower);
	        }
	    }

	    if (savedBorrowers.isEmpty()) {
	        throw new IllegalArgumentException("All borrowers emails already exist !");
	    }

	    return borrowerRepository.saveAll(savedBorrowers);
	}


	public void deleteBorrower(int id) {
		Borrower borrower = borrowerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + id));
		borrowerRepository.delete(borrower);
	}

	public Borrower updateBorrower(int id, Borrower updatedBorrower) {
		Borrower existingBorrower = getBorrower(id);

		if (updatedBorrower.getName() != null && !updatedBorrower.getName().isBlank()) {
			existingBorrower.setName(updatedBorrower.getName());
		}
		if (updatedBorrower.getEmail() != null && !updatedBorrower.getEmail().isBlank()) {
			existingBorrower.setEmail(updatedBorrower.getEmail());
		}
		if (updatedBorrower.getPhone() != null && !updatedBorrower.getPhone().isBlank()) {
			existingBorrower.setPhone(updatedBorrower.getPhone());
		}

		return borrowerRepository.save(existingBorrower);
	}
}
