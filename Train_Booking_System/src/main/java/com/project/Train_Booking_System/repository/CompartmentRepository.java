package com.project.Train_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Train_Booking_System.entity.Compartment;

public interface CompartmentRepository extends JpaRepository<Compartment,Long> {

}
