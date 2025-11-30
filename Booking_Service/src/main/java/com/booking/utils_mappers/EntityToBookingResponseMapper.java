package com.booking.utils_mappers;

import com.booking.entity.Booking;

import common.response.BookingResponse;

public class EntityToBookingResponseMapper {

	public static BookingResponse map(Booking booking) {
		return new BookingResponse(booking.getBookingCode(), booking.getStatus());

	}

}
