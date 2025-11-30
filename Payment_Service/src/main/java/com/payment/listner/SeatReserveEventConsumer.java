package com.payment.listner;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.payment.service.PaymentService;

import common.events.SeatReservedEvent;

import static common.commonEvents.KafkaConfigProperties.SEAT_BOOKING_EVENTS_TOPIC;
import static common.commonEvents.KafkaConfigProperties.PAYMENT_EVENTS_GROUP;

@Slf4j
@Service
public class SeatReserveEventConsumer {

	private static final Logger log = LoggerFactory.getLogger(SeatReserveEventConsumer.class);

	private final PaymentService paymentService;

	public SeatReserveEventConsumer(PaymentService paymentService) {
		super();
		this.paymentService = paymentService;
	}

	@KafkaListener(topics = SEAT_BOOKING_EVENTS_TOPIC, groupId = PAYMENT_EVENTS_GROUP)
	public void consume(SeatReservedEvent event) {
		try {
			log.info("Consumed SeatReservedEvent for bookingId: {} and event {}", event.bookingId(), event);
			if (event.reserved()) {
				paymentService.processPayment(event);
			} else {
				log.info("skipping payment processing as seat reservation failed for bookingId: {}", event.bookingId());
			}
		} catch (Exception e) {
			log.error("Error processing SeatReservedEvent for bookingId {}: {}", event.bookingId(), e.getMessage());
		}
	}
}
