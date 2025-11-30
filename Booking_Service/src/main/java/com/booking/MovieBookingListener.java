package com.booking;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.booking.service.BookingService;

import common.events.SeatReservedEvent;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class MovieBookingListener {
	private static final Logger log = LoggerFactory.getLogger(MovieBookingListener.class);

	@Autowired
	private BookingService bookingService;

	public MovieBookingListener(BookingService bookingService) {
		super();
		this.bookingService = bookingService;
	}

	@KafkaListener(topics = "SEAT_BOOKING_EVENTS_TOPIC", groupId = "MOVIE_BOOKING_EVENTS_GROUP")
	public void consumeSeatReservedEvent(SeatReservedEvent event) {
		log.info("MovieBookingListener:: Consuming seatReserved event");

		if (event.reserved()) {
			log.info("Booking process completed for bookingId: {}", event.bookingId());
		} else {
			// rollback
			log.info("Seat reservation failed for bookingId: {}", event.bookingId());
			bookingService.handleBookingOnSeatReservationFailure(event.bookingId());
		}

	}

}
