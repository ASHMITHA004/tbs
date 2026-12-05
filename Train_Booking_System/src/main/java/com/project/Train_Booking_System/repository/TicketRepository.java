package com.project.Train_Booking_System.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Train_Booking_System.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
	  Optional<Ticket> findByTicketNumber(String ticketNumber);

}
