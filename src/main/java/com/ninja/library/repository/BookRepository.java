package com.ninja.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ninja.library.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

	boolean existsByTitleAndAuthor(String title, String author);
	
}
