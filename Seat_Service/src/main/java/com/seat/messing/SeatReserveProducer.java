package com.seat.messing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.seat.lister.SeatInventoryListener;

import common.events.SeatReservedEvent;
import lombok.extern.slf4j.Slf4j;

import static common.commonEvents.KafkaConfigProperties.SEAT_BOOKING_EVENTS_TOPIC;

@Component
@Slf4j
public class SeatReserveProducer {
	private static final Logger log = LoggerFactory.getLogger(SeatReserveProducer.class);

	
	   private KafkaTemplate<String, SeatReservedEvent> template;

	    public SeatReserveProducer(KafkaTemplate<String, SeatReservedEvent> template) {
	        this.template = template;
	    }
	    public void publishSeatReserveEvents(SeatReservedEvent reservedEvent) {
	        try {
	            log.info("SeatReserveProducer:: Publishing seatReserved event for bookingId {}", reservedEvent.bookingId());
	            template.send(SEAT_BOOKING_EVENTS_TOPIC,reservedEvent.bookingId(), reservedEvent);
	        } catch (Exception e) {
	            log.error("SeatReserveProducer:: Error while publishing seatReserved event for bookingId {}: {}", reservedEvent.bookingId(), e.getMessage());
	        }
	    }

}
