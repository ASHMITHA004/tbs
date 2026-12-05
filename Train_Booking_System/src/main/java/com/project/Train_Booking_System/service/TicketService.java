package com.project.Train_Booking_System.service;

import com.project.Train_Booking_System.dto.response.CompartmentResponseDto;

public interface TicketService {
	  CompartmentResponseDto getTicket(String ticketNumber, String email);

}
