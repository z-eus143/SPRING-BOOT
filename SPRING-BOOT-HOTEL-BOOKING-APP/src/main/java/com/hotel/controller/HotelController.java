package com.hotel.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.entity.Hotel;
import com.hotel.repository.HotelRepository;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

	private final HotelRepository repository;

	public HotelController(HotelRepository repository) {
		this.repository = repository;
	}

	@PostMapping
	public ResponseEntity<String> saveHotel(@RequestBody Hotel hotel) {
		// TODO: process POST

		return ResponseEntity.status(HttpStatus.CREATED)
				.body("Hotel added with id : " + repository.save(hotel).getHid());
	}

	@GetMapping
	public ResponseEntity<List<Hotel>> getAll(@RequestParam(required = false) String name) {
		return ResponseEntity.status(HttpStatus.OK).body(repository.findByNameContainingAllIgnoreCase(name));
	}

	@GetMapping("/{hid}")
	public ResponseEntity<Hotel> getById(@PathVariable Long hid) {
		Hotel hotel = repository.findById(hid).orElseThrow(() -> new RuntimeException("Hotel Not Found"));
		return ResponseEntity.status(HttpStatus.OK).body(hotel);
	}

}
