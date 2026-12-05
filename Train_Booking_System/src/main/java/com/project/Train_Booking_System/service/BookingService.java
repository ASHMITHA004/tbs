package com.project.Train_Booking_System.service;

import java.util.List;

import com.project.Train_Booking_System.dto.request.BookingRequestDto;
import com.project.Train_Booking_System.dto.response.BookingResponseDto;

public interface BookingService {
	BookingResponseDto bookSeat(String email, BookingRequestDto request);

    List<BookingResponseDto> getMyBookings(String email);

    void cancelBooking(Long bookingId, String email);

}
