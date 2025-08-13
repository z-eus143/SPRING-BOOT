package com.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.entity.Booking;

public interface RoomRepository extends JpaRepository<Booking, Long> {

}
