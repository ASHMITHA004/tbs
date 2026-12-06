package com.project.Train_Booking_System.service;

import java.util.List;

import com.project.Train_Booking_System.dto.response.CompartmentResponseDto;
import com.project.Train_Booking_System.repository.CompartmentRepository;

public class CompartmentServiceImpl implements CompartmentService {
	private final CompartmentRepository compartmentRepository;

    public CompartmentServiceImpl(CompartmentRepository compartmentRepository) {
        this.compartmentRepository = compartmentRepository;
    }

    @Override
    public List<CompartmentResponseDto> getAllCompartments() {

        return compartmentRepository.findAll()
                .stream()
                .map(c -> new CompartmentResponseDto(
                        c.getId(),
                        c.getCompartmentName(),
                        c.getPrice()))
                .toList();
    }

}
