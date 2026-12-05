package com.project.Train_Booking_System.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class Booking {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    @JoinColumn(name = "user_id", nullable = false)
	    private User user;

	    @ManyToOne
	    @JoinColumn(name = "seat_id", nullable = false)
	    private Seat seat;

	    @Column(nullable = false)
	    private BigDecimal fare;

	    @Column(nullable = false)
	    private String status = "CONFIRMED";

	    @Column(nullable = false)
	    private LocalDateTime bookingTime;

	    public Booking() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public User getUser() {
	        return user;
	    }

	    public void setUser(User user) {
	        this.user = user;
	    }

	    public Seat getSeat() {
	        return seat;
	    }

	    public void setSeat(Seat seat) {
	        this.seat = seat;
	    }

	    public BigDecimal getFare() {
	        return fare;
	    }

	    public void setFare(BigDecimal fare) {
	        this.fare = fare;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public LocalDateTime getBookingTime() {
	        return bookingTime;
	    }

	    public void setBookingTime(LocalDateTime bookingTime) {
	        this.bookingTime = bookingTime;
	    }

}
