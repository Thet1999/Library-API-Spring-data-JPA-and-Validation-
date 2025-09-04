package com.ninja.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ninja.library.entity.Borrower;

public interface BorrowerRepository extends JpaRepository<Borrower, Integer> {
	
	boolean existsByEmail(String email);


}
