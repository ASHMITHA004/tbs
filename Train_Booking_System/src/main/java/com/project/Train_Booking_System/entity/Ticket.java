package com.project.Train_Booking_System.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tickets")
public class Ticket {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false, unique = true)
	    private String ticketNumber;

	    @OneToOne
	    @JoinColumn(name = "booking_id", nullable = false, unique = true)
	    private Booking booking;

	    @Column(nullable = false)
	    private LocalDateTime issuedAt;

	    public Ticket() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public String getTicketNumber() {
	        return ticketNumber;
	    }

	    public void setTicketNumber(String ticketNumber) {
	        this.ticketNumber = ticketNumber;
	    }

	    public Booking getBooking() {
	        return booking;
	    }

	    public void setBooking(Booking booking) {
	        this.booking = booking;
	    }

	    public LocalDateTime getIssuedAt() {
	        return issuedAt;
	    }

	    public void setIssuedAt(LocalDateTime issuedAt) {
	        this.issuedAt = issuedAt;
	    }

}
