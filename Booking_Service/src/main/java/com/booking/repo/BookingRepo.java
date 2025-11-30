package com.booking.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.booking.entity.Booking;

public interface BookingRepo extends JpaRepository<Booking, Long> {
	Booking findByBookingCode(String bookingId);
}
