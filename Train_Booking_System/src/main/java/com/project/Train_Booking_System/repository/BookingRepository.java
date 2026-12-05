package com.project.Train_Booking_System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Train_Booking_System.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	    List<Booking> findByUserEmailOrderByBookingTimeDesc(String email);

	    Optional<Booking> findByIdAndUserEmail(Long id, String email);
	}

