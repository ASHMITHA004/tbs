package com.project.Train_Booking_System.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Train_Booking_System.dto.response.CompartmentResponseDto;
import com.project.Train_Booking_System.service.CompartmentService;

@RestController
@RequestMapping("/api/compartments")
public class CompartmentController {
	private final CompartmentService compartmentService;

    public CompartmentController(CompartmentService compartmentService) {
        this.compartmentService = compartmentService;
    }

    @GetMapping
    public List<CompartmentResponseDto> getAllCompartments() {
        return compartmentService.getAllCompartments();
    }

}
