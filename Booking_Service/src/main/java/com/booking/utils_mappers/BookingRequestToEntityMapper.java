package com.booking.utils_mappers;

import java.util.UUID;

import com.booking.entity.Booking;

import common.request.BookingRequest;

public class BookingRequestToEntityMapper {

	public static Booking Map(BookingRequest request) {
		var reservationCode = UUID.randomUUID().toString().split("-")[0];
		Booking booking = new Booking();
		booking.setId(System.currentTimeMillis());
		booking.setShowId(request.showId());
		booking.setSeatIds(request.seatIds());
		booking.setUserID(request.userId());
		booking.setStatus("CONFIRMED");
		booking.setCreatedAt(java.time.Instant.now());
		booking.setAmount(request.amount());
		return booking;

	}

}
