package com.project.Train_Booking_System.service;

import java.util.List;

import com.project.Train_Booking_System.dto.response.CompartmentResponseDto;

public interface CompartmentService {
	  List<CompartmentResponseDto> getAllCompartments();

}
