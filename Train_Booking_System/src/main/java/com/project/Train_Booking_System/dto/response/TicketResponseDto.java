package com.project.Train_Booking_System.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class TicketResponseDto {
	  private String ticketNumber;
	    private Long bookingId;
	    private String passengerName;
	    private String passengerEmail;
	    private String compartmentName;
	    private String seatNumber;
	    private BigDecimal fare;
	    private String bookingStatus;
	    private LocalDateTime issuedAt;

	    public TicketResponseDto() {
	    }

	    public TicketResponseDto(String ticketNumber, Long bookingId,
	            String passengerName, String passengerEmail,
	            String compartmentName, String seatNumber,
	            BigDecimal fare, String bookingStatus,
	            LocalDateTime issuedAt) {

	        this.ticketNumber = ticketNumber;
	        this.bookingId = bookingId;
	        this.passengerName = passengerName;
	        this.passengerEmail = passengerEmail;
	        this.compartmentName = compartmentName;
	        this.seatNumber = seatNumber;
	        this.fare = fare;
	        this.bookingStatus = bookingStatus;
	        this.issuedAt = issuedAt;
	    }

	    public String getTicketNumber() {
	        return ticketNumber;
	    }

	    public Long getBookingId() {
	        return bookingId;
	    }

	    public String getPassengerName() {
	        return passengerName;
	    }

	    public String getPassengerEmail() {
	        return passengerEmail;
	    }

	    public String getCompartmentName() {
	        return compartmentName;
	    }

	    public String getSeatNumber() {
	        return seatNumber;
	    }

	    public BigDecimal getFare() {
	        return fare;
	    }

	    public String getBookingStatus() {
	        return bookingStatus;
	    }

	    public LocalDateTime getIssuedAt() {
	        return issuedAt;
	    }

}
