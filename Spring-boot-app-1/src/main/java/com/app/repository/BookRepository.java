package com.app.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.app.model.Book;

@Repository
public interface BookRepository extends CrudRepository<Book, Integer> {
	// Example: find books by title
	List<Book> findByTitle(String title);

	// Example: find books by author
	List<Book> findByAuther(String auther);

	// Example: find all books priced below given value
	List<Book> findByPriceLessThan(double price);
}
