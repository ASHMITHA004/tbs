package com.project.Train_Booking_System.service;


import com.project.Train_Booking_System.dto.response.TicketResponseDto;

public interface TicketService {
	  TicketResponseDto getTicket(String ticketNumber, String email);

}
