package com.booking.messaging;

import static common.commonEvents.KafkaConfigProperties.MOVIE_BOOKING_EVENTS_TOPIC;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import common.events.BookingCreatedEvents;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class BookingEventProducer {

	@Autowired
	private KafkaTemplate<String, Object> template;

	public BookingEventProducer(KafkaTemplate<String, Object> template) {
		this.template = template;
	}

	public void publishBookingEvents(BookingCreatedEvents createdEvent) {
		try {
			// log.info("Publishing booking event with id : {}", createdEvent.bookingId());
			template.send(MOVIE_BOOKING_EVENTS_TOPIC, createdEvent.bookingId(), createdEvent);
		} catch (Exception e) {
			// log.error("Error while publishing booking event for id : {}",
			// createdEvent.bookingId(), e);
		}
	}
}
