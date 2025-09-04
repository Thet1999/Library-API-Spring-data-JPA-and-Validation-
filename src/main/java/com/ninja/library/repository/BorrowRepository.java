package com.ninja.library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ninja.library.entity.BorrowHistory;
import com.ninja.library.entity.BorrowRecordStatus;

public interface BorrowRepository extends JpaRepository<BorrowHistory, Integer> {

	// Get histories for a borrower  
	List<BorrowHistory> findByBorrower_BorrowerId(int borrowerId);

	// Get histories for a book  
	List<BorrowHistory> findByBook_BookId(int bookId);

	// Get histories by status
	List<BorrowHistory> findByBorrowRecStatus(BorrowRecordStatus status);

	Optional<BorrowHistory> findByBorrower_BorrowerIdAndBook_BookIdAndBorrowRecStatus(int borrowerId, int bookId,
			BorrowRecordStatus status);

	Optional<BorrowHistory> findTopByBorrower_BorrowerIdAndBook_BookIdAndBorrowRecStatusOrderByHistoryIdAsc(
	        int borrowerId, int bookId, BorrowRecordStatus status);


}
