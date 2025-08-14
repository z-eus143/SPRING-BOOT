package com.hotel.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.dto.BookingRequestDTO;
import com.hotel.entity.Booking;
import com.hotel.entity.Hotel;
import com.hotel.repository.HotelRepository;
import com.hotel.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

	private final BookingService bookingService;
	private final HotelRepository repository;

	public BookingController(BookingService bookingService, HotelRepository repository) {
		this.bookingService = bookingService;
		this.repository = repository;
	}

	/**
	 * Create a new booking (USER role only)
	 */
	@PreAuthorize("hasRole('USER')")
	@PostMapping
	public ResponseEntity<String> book(@RequestBody BookingRequestDTO bookingDto) {
		String message = bookingService.createBooking(bookingDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	/**
	 * Search hotels by name or location (ADMIN , USER)
	 */
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/search")
	public ResponseEntity<List<Hotel>> search(@RequestParam String nameOrLocation) {
		List<Hotel> hotels = repository.findByLocationOrNameContainingAllIgnoreCase(nameOrLocation, nameOrLocation);
		return ResponseEntity.ok(hotels);
	}

	/**
	 * Get booking details by ID (ADMIN , USER)
	 */
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/{id}")
	public ResponseEntity<Booking> getById(@PathVariable Long id) {
		Booking booking = bookingService.findById(id).orElseThrow(() -> new RuntimeException("Booking Not Found"));
		return ResponseEntity.ok(booking);
	}

	/**
	 * Cancel a booking by ID (USER role only)
	 */
	@PreAuthorize("hasRole('USER')")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> cancelBooking(@PathVariable Long id) {
		bookingService.cancelBooking(id);
		return ResponseEntity.ok("Booking cancelled successfully.");
	}
}
