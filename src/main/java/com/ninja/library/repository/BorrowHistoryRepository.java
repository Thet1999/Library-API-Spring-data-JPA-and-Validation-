package com.ninja.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ninja.library.entity.BorrowHistory;

public interface BorrowHistoryRepository extends JpaRepository<BorrowHistory, Integer>{

}
