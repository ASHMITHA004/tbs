package com.project.Train_Booking_System.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "compartments")
public class Compartment {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false, unique = true)
	    private String compartmentName;

	    @Column(nullable = false)
	    private BigDecimal price;

	    @OneToMany(mappedBy = "compartment",
	               cascade = CascadeType.ALL)
	    private List<Seat> seats = new ArrayList<>();

	    public Compartment() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getCompartmentName() {
	        return compartmentName;
	    }

	    public void setCompartmentName(String compartmentName) {
	        this.compartmentName = compartmentName;
	    }

	    public BigDecimal getPrice() {
	        return price;
	    }

	    public void setPrice(BigDecimal price) {
	        this.price = price;
	    }

	    public List<Seat> getSeats() {
	        return seats;
	    }

	    public void setSeats(List<Seat> seats) {
	        this.seats = seats;
	    }

}
