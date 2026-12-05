package com.project.Train_Booking_System.service;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.Train_Booking_System.dto.request.LoginRequestDto;
import com.project.Train_Booking_System.dto.request.UserRequestDto;
import com.project.Train_Booking_System.dto.response.LoginResponseDto;
import com.project.Train_Booking_System.dto.response.UserResponseDto;
import com.project.Train_Booking_System.entity.User;
import com.project.Train_Booking_System.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService {
	 private final UserRepository userRepository;
	    private final PasswordEncoder passwordEncoder;
	    private final AuthenticationManager authenticationManager;
	    private final JWTService jwtService;

	    public UserServiceImpl(
	            UserRepository userRepository,
	            PasswordEncoder passwordEncoder,
	            AuthenticationManager authenticationManager,
	            JWTService jwtService) {

	        this.userRepository = userRepository;
	        this.passwordEncoder = passwordEncoder;
	        this.authenticationManager = authenticationManager;
	        this.jwtService = jwtService;
	    }

	    @Override
	    @Transactional
	    public UserResponseDto register(UserRequestDto request) {

	        if (userRepository.existsByEmail(request.getEmail())) {
	            throw new RuntimeException("Email already registered");
	        }

	        User user = new User();

	        user.setName(request.getName());
	        user.setEmail(request.getEmail());

	        user.setPassword(
	                passwordEncoder.encode(request.getPassword()));

	        user.setRole("USER");

	        User savedUser = userRepository.save(user);

	        return new UserResponseDto(
	                savedUser.getId(),
	                savedUser.getName(),
	                savedUser.getEmail(),
	                savedUser.getRole()
	        );
	    }

	    @Override
	    public LoginResponseDto login(LoginRequestDto request) {

	        authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        request.getEmail(),
	                        request.getPassword()
	                )
	        );

	        User user = userRepository.findByEmail(request.getEmail())
	                .orElseThrow(() ->
	                        new RuntimeException("User not found"));

	        String token = jwtService.generateToken(user);

	        return new LoginResponseDto(
	                token,
	                user.getName(),
	                user.getEmail()
	        );
	    }

}
