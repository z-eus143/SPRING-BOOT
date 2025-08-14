package com.hotel.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

	List<Hotel> findByNameContainingAllIgnoreCase(String name);

	List<Hotel> findByLocationOrNameContainingAllIgnoreCase(String nameOrLocation, String nameOrLocation2);

}
