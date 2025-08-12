package com.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.hotel.entity.AppUser;

public interface UserRepository extends JpaRepository<AppUser, Integer> {

    Optional<AppUser> findByUsername(String username);

}
