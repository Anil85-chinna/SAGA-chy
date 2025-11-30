package com.seat.lister;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.seat.service.SeatInventoryService;

import common.events.BookingCreatedEvents;

import static common.commonEvents.KafkaConfigProperties.MOVIE_BOOKING_EVENTS_TOPIC;
import static common.commonEvents.KafkaConfigProperties.SEAT_BOOKING_EVENTS_GROUP;

@Component
@Slf4j
public class SeatInventoryListener {
	private static final Logger log = LoggerFactory.getLogger(SeatInventoryListener.class);

	private final SeatInventoryService seatInventoryService;

	public SeatInventoryListener(SeatInventoryService seatInventoryService) {
		this.seatInventoryService = seatInventoryService;
	}

	@KafkaListener(topics = MOVIE_BOOKING_EVENTS_TOPIC, groupId = SEAT_BOOKING_EVENTS_GROUP)
	public void consumeBookingEvents(BookingCreatedEvents event) {
		// Logic to update seat inventory based on booking event
		log.info("SeatInventoryListener:: Consuming bookingCreated event for bookingId {}", event.bookingId());
		seatInventoryService.handleBooking(event);
	}

}