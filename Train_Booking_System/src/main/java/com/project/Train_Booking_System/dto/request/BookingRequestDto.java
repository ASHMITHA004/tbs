package com.project.Train_Booking_System.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookingRequestDto {
	
	    @NotNull(message = "Seat ID is required")
	    @Positive(message = "Seat ID must be positive")
	    private Long seatId;

	    public Long getSeatId() {
	        return seatId;
	    }

	    public void setSeatId(Long seatId) {
	        this.seatId = seatId;
	    }

}
