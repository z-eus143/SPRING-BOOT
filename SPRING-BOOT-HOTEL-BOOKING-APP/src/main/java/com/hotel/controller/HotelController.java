package com.hotel.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.entity.Hotel;
import com.hotel.exception.HotelNotFoundException;
import com.hotel.repository.HotelRepository;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

	private final HotelRepository repository;

	public HotelController(HotelRepository repository) {
		this.repository = repository;
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> saveHotel(@RequestBody Hotel hotel) {
		Hotel savedHotel = repository.save(hotel);
		return ResponseEntity.status(201).body("Hotel added with id : " + savedHotel.getId());
	}

	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public ResponseEntity<List<Hotel>> getAll(@RequestParam(required = false) String name) {
		if (name == null || name.isBlank()) {
			return ResponseEntity.ok(repository.findAll());
		}
		return ResponseEntity.ok(repository.findByNameContainingAllIgnoreCase(name));
	}

	@GetMapping("/{hid}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Hotel> getById(@PathVariable Long id) {
		Hotel hotel = repository.findById(id)
				.orElseThrow(() -> new HotelNotFoundException("Hotel with ID " + id + " not found"));
		return ResponseEntity.ok(hotel);
	}
}
