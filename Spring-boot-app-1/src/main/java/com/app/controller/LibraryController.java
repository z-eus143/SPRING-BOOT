package com.app.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Book;
import com.app.model.Library;
import com.app.repository.BookRepository;
import com.app.repository.LibraryRepository;

@RestController
@RequestMapping("/api")
public class LibraryController {

	@Autowired
	private LibraryRepository libraryRepository;

	@Autowired
	private BookRepository bookRepository;

	// ================== Library APIs ===================

	// Create a new library (with or without books)
	@PostMapping("/libraries")
	public Library createLibrary(@RequestBody Library library) {
		return libraryRepository.save(library);
	}

	// Get all libraries
	@GetMapping("/libraries")
	public Iterable<Library> getAllLibraries() {
		return libraryRepository.findAll();
	}

	// Get a library by ID
	@GetMapping("/libraries/{id}")
	public Library getLibraryById(@PathVariable int id) {
		return libraryRepository.findById(id).orElse(null);
	}

	// ================== Book APIs ===================

	// Add a book to a library (manually add to library's book list)
	@PostMapping("/libraries/{libraryId}/books")
	public Library addBookToLibrary(@PathVariable int libraryId, @RequestBody Book book) {
		Optional<Library> libraryOpt = libraryRepository.findById(libraryId);
		if (libraryOpt.isPresent()) {
			Library library = libraryOpt.get();

			// Initialize books list if null
			List<Book> books = library.getBooks();
			if (books == null) {
				books = new ArrayList<>();
			}

			books.add(book);
			library.setBooks(books); // Update library with new book

			return libraryRepository.save(library); // Cascade saves book too
		} else {
			return null;
		}
	}

	// Get all books in a library
	@GetMapping("/libraries/{libraryId}/books")
	public List<Book> getBooksInLibrary(@PathVariable int libraryId) {
		Optional<Library> libraryOpt = libraryRepository.findById(libraryId);
		if (libraryOpt.isPresent()) {
			return libraryOpt.get().getBooks();
		} else {
			return null;
		}
	}

	// Get all books
	@GetMapping("/books")
	public Iterable<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	// Get book by ID
	@GetMapping("/books/{id}")
	public Book getBookById(@PathVariable int id) {
		return bookRepository.findById(id).orElse(null);
	}
}
