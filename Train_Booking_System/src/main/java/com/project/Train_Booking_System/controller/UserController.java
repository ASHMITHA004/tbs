package com.project.Train_Booking_System.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Train_Booking_System.dto.request.LoginRequestDto;
import com.project.Train_Booking_System.dto.request.UserRequestDto;
import com.project.Train_Booking_System.dto.response.LoginResponseDto;
import com.project.Train_Booking_System.dto.response.ResponseStructure;
import com.project.Train_Booking_System.dto.response.UserResponseDto;
import com.project.Train_Booking_System.service.UserService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class UserController {
	 private final UserService userService;

	    public UserController(UserService userService) {
	        this.userService = userService;
	    }

	    @PostMapping("/register")
	    public ResponseEntity<ResponseStructure<UserResponseDto>> register(
	            @Valid @RequestBody UserRequestDto request) {

	        UserResponseDto response = userService.register(request);

	        ResponseStructure<UserResponseDto> structure =
	                new ResponseStructure<>(
	                        201,
	                        "User registered successfully",
	                        response
	                );

	        return new ResponseEntity<>(
	                structure,
	                HttpStatus.CREATED
	        );
	    }

	    @PostMapping("/login")
	    public ResponseEntity<ResponseStructure<LoginResponseDto>> login(
	            @Valid @RequestBody LoginRequestDto request) {

	        LoginResponseDto response = userService.login(request);

	        ResponseStructure<LoginResponseDto> structure =
	                new ResponseStructure<>(
	                        200,
	                        "Login successful",
	                        response
	                );

	        return ResponseEntity.ok(structure);
	    }

}
