package com.app.model;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Library {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int libraryId;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false)
	private String address;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime dateTime;
	@OneToMany(cascade = CascadeType.ALL)
	private List<Book> books;

	public Library(int libraryId, String name, String address, LocalDateTime dateTime, List<Book> books) {
		this.libraryId = libraryId;
		this.name = name;
		this.address = address;
		this.dateTime = dateTime;
		this.books = books;
	}

	public Library() {
	}

	public int getLibraryId() {
		return libraryId;
	}

	public void setLibraryId(int libraryId) {
		this.libraryId = libraryId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	public List<Book> getBooks() {
		return books;
	}

	public void setBooks(List<Book> books) {
		this.books = books;
	}

}
