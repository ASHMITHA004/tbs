package com.project.Train_Booking_System.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingResponseDto {
	private Long bookingId;
    private String passengerName;
    private String seatNumber;
    private String compartmentName;
    private BigDecimal fare;
    private String status;
    private LocalDateTime bookingTime;
    private String ticketNumber;

    public BookingResponseDto() {
    }

    public BookingResponseDto(Long bookingId, String passengerName,
            String seatNumber, String compartmentName,
            BigDecimal fare, String status,
            LocalDateTime bookingTime, String ticketNumber) {

        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.seatNumber = seatNumber;
        this.compartmentName = compartmentName;
        this.fare = fare;
        this.status = status;
        this.bookingTime = bookingTime;
        this.ticketNumber = ticketNumber;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getCompartmentName() {
        return compartmentName;
    }

    public BigDecimal getFare() {
        return fare;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

}
