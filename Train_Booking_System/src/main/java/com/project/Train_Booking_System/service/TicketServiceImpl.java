package com.project.Train_Booking_System.service;


import com.project.Train_Booking_System.dto.response.TicketResponseDto;
import com.project.Train_Booking_System.entity.Booking;
import com.project.Train_Booking_System.entity.Ticket;
import com.project.Train_Booking_System.repository.TicketRepository;

import jakarta.transaction.Transactional;

public class TicketServiceImpl implements TicketService {
	  private final TicketRepository ticketRepository;

	    public TicketServiceImpl(TicketRepository ticketRepository) {
	        this.ticketRepository = ticketRepository;
	    }

	    @Transactional
	    public TicketResponseDto getTicket(String ticketNumber, String email) {

	        Ticket ticket = ticketRepository.findByTicketNumber(ticketNumber)
	                .orElseThrow(() -> new RuntimeException("Ticket not found"));

	        Booking booking = ticket.getBooking();

	        if (!booking.getUser().getEmail().equals(email)) {
	            throw new RuntimeException("You cannot access another user's ticket");
	        }

	        return new TicketResponseDto(
	                ticket.getTicketNumber(),
	                booking.getId(),
	                booking.getUser().getName(),
	                booking.getUser().getEmail(),
	                booking.getSeat().getCompartment().getCompartmentName(),
	                booking.getSeat().getSeatNumber(),
	                booking.getFare(),
	                booking.getStatus(),
	                ticket.getIssuedAt()
	        );
	    }

}
