package com.project.Train_Booking_System.service;

import java.util.List;

import com.project.Train_Booking_System.dto.response.SeatResponseDto;
import com.project.Train_Booking_System.entity.Seat;
import com.project.Train_Booking_System.repository.CompartmentRepository;
import com.project.Train_Booking_System.repository.SeatRepository;

public class SeatServiceImpl implements SeatService {
	   private final SeatRepository seatRepository;
	    private final CompartmentRepository compartmentRepository;

	    public SeatServiceImpl(SeatRepository seatRepository,
	                           CompartmentRepository compartmentRepository) {
	        this.seatRepository = seatRepository;
	        this.compartmentRepository = compartmentRepository;
	    }

	    @Override
	    public List<SeatResponseDto> getSeatsByCompartment(Long compartmentId) {

	        if (!compartmentRepository.existsById(compartmentId)) {
	            throw new RuntimeException("Compartment not found");
	        }

	        List<Seat> seats = seatRepository.findByCompartmentId(compartmentId);

	        return seats.stream()
	                .map(s -> new SeatResponseDto(
	                        s.getId(),
	                        s.getSeatNumber(),
	                        s.getStatus(),
	                        s.getCompartment().getId()))
	                .toList();
	    }

}
