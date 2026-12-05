package com.project.Train_Booking_System.service;

import com.project.Train_Booking_System.dto.request.LoginRequestDto;
import com.project.Train_Booking_System.dto.request.UserRequestDto;
import com.project.Train_Booking_System.dto.response.LoginResponseDto;
import com.project.Train_Booking_System.dto.response.UserResponseDto;

public interface UserService {

    UserResponseDto register(UserRequestDto request);

    LoginResponseDto login(LoginRequestDto request);
}



