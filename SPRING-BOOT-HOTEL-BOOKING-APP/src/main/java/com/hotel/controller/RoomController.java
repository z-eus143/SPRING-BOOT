package com.hotel.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.entity.Room;
import com.hotel.repository.RoomRepository;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

	private final RoomRepository repository;

	public RoomController(RoomRepository repository) {
		this.repository = repository;
	}

	// Only ADMIN can add rooms
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<String> save(@RequestBody Room room) {
		return ResponseEntity.status(HttpStatus.CREATED).body("Room added with id : " + repository.save(room).getId());
	}

	// Both ADMIN and USER can view available rooms for a hotel
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/{hotelId}")
	public ResponseEntity<List<Room>> getByHotelAvailableRooms(@PathVariable Long id) {
		return ResponseEntity.ok(repository.findByHotelIdAndAvailabilityTrue(id));
	}
}
