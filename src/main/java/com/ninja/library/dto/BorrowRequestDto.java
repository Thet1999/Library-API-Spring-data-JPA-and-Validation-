package com.ninja.library.dto;

import java.time.LocalDate;

public class BorrowRequestDto {
	
	private int bookId;
	private int borrowerId;
	
	
	public BorrowRequestDto(int bookId, int borrowerId) {
		super();
		this.bookId = bookId;
		this.borrowerId = borrowerId;
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public int getBorrowerId() {
		return borrowerId;
	}
	public void setBorrowerId(int borrowerId) {
		this.borrowerId = borrowerId;
	} 

	
	
}
