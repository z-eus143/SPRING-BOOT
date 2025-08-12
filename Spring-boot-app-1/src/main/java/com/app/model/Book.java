package com.app.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int bookId;
	@Column(nullable = false, unique = true)
	private String title;
	@Column(nullable = false)
	private String auther;
	@Column(nullable = false)
	private double price;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime dateTime;

	public Book() {
	}

	public Book(int bookId, String title, String auther, double price, LocalDateTime dateTime) {
		this.bookId = bookId;
		this.title = title;
		this.auther = auther;
		this.price = price;
		this.dateTime = dateTime;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuther() {
		return auther;
	}

	public void setAuther(String auther) {
		this.auther = auther;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}
}
