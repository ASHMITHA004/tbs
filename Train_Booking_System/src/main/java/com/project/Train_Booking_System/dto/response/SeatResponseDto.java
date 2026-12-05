package com.project.Train_Booking_System.dto.response;

public class SeatResponseDto {
	    private Long id;
	    private String seatNumber;
	    private String status;
	    private Long compartmentId;

	    public SeatResponseDto() {
	    }

	    public SeatResponseDto(Long id, String seatNumber,
	                           String status, Long compartmentId) {
	        this.id = id;
	        this.seatNumber = seatNumber;
	        this.status = status;
	        this.compartmentId = compartmentId;
	    }

	    public Long getId() {
	        return id;
	    }

	    public String getSeatNumber() {
	        return seatNumber;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public Long getCompartmentId() {
	        return compartmentId;
	    }
	
}


