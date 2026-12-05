package com.project.Train_Booking_System.service;

import java.util.List;

import com.project.Train_Booking_System.dto.response.SeatResponseDto;

public interface SeatService {
	   List<SeatResponseDto> getSeatsByCompartment(Long compartmentId);

}
