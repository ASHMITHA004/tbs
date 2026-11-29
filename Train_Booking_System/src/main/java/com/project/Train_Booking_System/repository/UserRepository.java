package com.project.Train_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.Train_Booking_System.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

//    Optional<User> findByEmail(String email);
//
//    boolean existsByEmail(String email);
}



