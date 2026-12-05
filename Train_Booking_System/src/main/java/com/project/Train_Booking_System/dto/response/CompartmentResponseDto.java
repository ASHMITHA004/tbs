package com.project.Train_Booking_System.dto.response;

import java.math.BigDecimal;

public class CompartmentResponseDto {
	private Long id;
    private String compartmentName;
    private BigDecimal price;

    public CompartmentResponseDto() {
    }

    public CompartmentResponseDto(Long id, String compartmentName,
                                  BigDecimal price) {
        this.id = id;
        this.compartmentName = compartmentName;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getCompartmentName() {
        return compartmentName;
    }

    public BigDecimal getPrice() {
        return price;
    }
}


