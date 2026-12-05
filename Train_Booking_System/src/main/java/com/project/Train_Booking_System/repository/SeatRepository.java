package com.project.Train_Booking_System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.project.Train_Booking_System.entity.Seat;

import jakarta.persistence.LockModeType;

public interface SeatRepository extends JpaRepository<Seat, Long> {
	
	    List<Seat> findByCompartmentId(Long compartmentId);

	    List<Seat> findByStatus(String status);
	    
//	    @Lock(LockModeType.PESSIMISTIC_WRITE)
//	    @Query("SELECT s FROM Seat s WHERE s.id = :id")
//	    Optional<Seat> findByIdForUpdate(@Param("id") Long id);

}
