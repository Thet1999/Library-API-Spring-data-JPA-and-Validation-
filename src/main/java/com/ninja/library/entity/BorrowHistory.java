package com.ninja.library.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BorrowHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int historyId;

	@ManyToOne
	@JoinColumn(name = "borrower_id")
	private Borrower borrower;

	@ManyToOne
	@JoinColumn(name = "book_id")
	private Book book;

	private LocalDate borrowDate;
	private LocalDate returnDate;
	@Enumerated(EnumType.STRING)
	private BorrowRecordStatus borrowRecStatus;

	public int getHistoryId() {
		return historyId;
	}

	public void setHistoryId(int historyId) {
		this.historyId = historyId;
	}

	public Borrower getBorrower() {
		return borrower;
	}

	public void setBorrower(Borrower borrower) {
		this.borrower = borrower;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public LocalDate getBorrowDate() {
		return borrowDate;
	}

	public void setBorrowDate(LocalDate borrowDate) {
		this.borrowDate = borrowDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}

	public BorrowRecordStatus getBorrwoRecStatus() {
		return borrowRecStatus;
	}

	public void setBorrwoRecStatus(BorrowRecordStatus borrwoRecStatus) {
		this.borrowRecStatus = borrwoRecStatus;
	}

}
