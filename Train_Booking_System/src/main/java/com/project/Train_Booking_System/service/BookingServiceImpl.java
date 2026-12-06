package com.project.Train_Booking_System.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.project.Train_Booking_System.dto.request.BookingRequestDto;
import com.project.Train_Booking_System.dto.response.BookingResponseDto;
import com.project.Train_Booking_System.entity.Booking;
import com.project.Train_Booking_System.entity.Seat;
import com.project.Train_Booking_System.entity.Ticket;
import com.project.Train_Booking_System.entity.User;
import com.project.Train_Booking_System.repository.BookingRepository;
import com.project.Train_Booking_System.repository.SeatRepository;
import com.project.Train_Booking_System.repository.TicketRepository;
import com.project.Train_Booking_System.repository.UserRepository;

import jakarta.transaction.Transactional;

public class BookingServiceImpl implements BookingService {
	   private final BookingRepository bookingRepository;
	    private final SeatRepository seatRepository;
	    private final UserRepository userRepository;
	    private final TicketRepository ticketRepository;

	    public BookingServiceImpl(
	            BookingRepository bookingRepository,
	            SeatRepository seatRepository,
	            UserRepository userRepository,
	            TicketRepository ticketRepository) {

	        this.bookingRepository = bookingRepository;
	        this.seatRepository = seatRepository;
	        this.userRepository = userRepository;
	        this.ticketRepository = ticketRepository;
	    }

	    @Override
	    @Transactional
	    public BookingResponseDto bookSeat(String email, BookingRequestDto request) {

	        User user = userRepository.findByEmail(email)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        Seat seat = seatRepository.findByIdForUpdate(request.getSeatId())
	                .orElseThrow(() -> new RuntimeException("Seat not found"));

	        if (!"AVAILABLE".equals(seat.getStatus())) {
	            throw new RuntimeException("Seat is already booked");
	        }

	        seat.setStatus("BOOKED");
	        seatRepository.save(seat);

	        Booking booking = new Booking();
	        booking.setUser(user);
	        booking.setSeat(seat);
	        booking.setFare(seat.getCompartment().getPrice());
	        booking.setStatus("CONFIRMED");
	        booking.setBookingTime(LocalDateTime.now());

	        Booking savedBooking = bookingRepository.save(booking);

	        Ticket ticket = new Ticket();
	        ticket.setBooking(savedBooking);
	        ticket.setTicketNumber("TKT-" + UUID.randomUUID()
	                .toString().substring(0, 8).toUpperCase());
	        ticket.setIssuedAt(LocalDateTime.now());

	        Ticket savedTicket = ticketRepository.save(ticket);

	        return mapToResponse(savedBooking, savedTicket.getTicketNumber());
	    }

	    @Override
	    @Transactional
	    public List<BookingResponseDto> getMyBookings(String email) {

	        return bookingRepository.findByUserEmailOrderByBookingTimeDesc(email)
	                .stream()
	                .map(booking -> {

	                    String ticketNumber = ticketRepository
	                            .findAll()
	                            .stream()
	                            .filter(t -> t.getBooking().getId()
	                                    .equals(booking.getId()))
	                            .map(Ticket::getTicketNumber)
	                            .findFirst()
	                            .orElse(null);

	                    return mapToResponse(booking, ticketNumber);
	                })
	                .toList();
	    }

	    @Override
	    @Transactional
	    public void cancelBooking(Long bookingId, String email) {

	        Booking booking = bookingRepository.findByIdAndUserEmail(
	                bookingId, email)
	                .orElseThrow(() -> new RuntimeException(
	                        "Booking not found for this user"));

	        if (!"CONFIRMED".equals(booking.getStatus())) {
	            throw new RuntimeException("Booking is already cancelled");
	        }

	        Seat seat = seatRepository.findByIdForUpdate(
	                booking.getSeat().getId())
	                .orElseThrow(() -> new RuntimeException("Seat not found"));

	        booking.setStatus("CANCELLED");
	        seat.setStatus("AVAILABLE");

	        bookingRepository.save(booking);
	        seatRepository.save(seat);
	    }

	    private BookingResponseDto mapToResponse(
	            Booking booking, String ticketNumber) {

	        return new BookingResponseDto(
	                booking.getId(),
	                booking.getUser().getName(),
	                booking.getSeat().getSeatNumber(),
	                booking.getSeat().getCompartment().getCompartmentName(),
	                booking.getFare(),
	                booking.getStatus(),
	                booking.getBookingTime(),
	                ticketNumber
	        );
	    }

}
