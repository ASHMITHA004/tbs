package com.project.Train_Booking_System.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "seats",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"seat_number", "compartment_id"}
        )
    }
   )
public class Seat {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "seat_number", nullable = false)
	    private String seatNumber;

	    @Column(nullable = false)
	    private String status = "AVAILABLE";

	    @ManyToOne
	    @JoinColumn(name = "compartment_id", nullable = false)
	    private Compartment compartment;

	    public Seat() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getSeatNumber() {
	        return seatNumber;
	    }

	    public void setSeatNumber(String seatNumber) {
	        this.seatNumber = seatNumber;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public Compartment getCompartment() {
	        return compartment;
	    }

	    public void setCompartment(Compartment compartment) {
	        this.compartment = compartment;
	    }

}
