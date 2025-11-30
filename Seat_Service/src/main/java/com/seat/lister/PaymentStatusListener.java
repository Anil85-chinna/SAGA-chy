  package com.seat.lister;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.seat.service.SeatInventoryService;

import common.events.BookingPayment;
import lombok.extern.slf4j.Slf4j;

import static common.commonEvents.KafkaConfigProperties.PAYMENT_EVENTS_TOPIC;
import static common.commonEvents.KafkaConfigProperties.SEAT_BOOKING_EVENTS_GROUP;

@Component
@Slf4j
public class PaymentStatusListener {
	private SeatInventoryService service;
	private static final Logger log = LoggerFactory.getLogger(PaymentStatusListener.class);

	public PaymentStatusListener(SeatInventoryService service) {
		this.service = service;
	}

	@KafkaListener(topics = PAYMENT_EVENTS_TOPIC, groupId = SEAT_BOOKING_EVENTS_GROUP)
	public void consumePaymentStatusEvent(BookingPayment bookingPayment) {
		log.info("PaymentStatusListener:: Consuming Booking payment status event {}", bookingPayment.bookingId());

		if (bookingPayment.paymentCompleted()) {
			log.info("Payment status succeeded for bookingId: {}", bookingPayment.bookingId());
		} else {
			log.info("Payment failed for bookingId: {}, releasing seats.", bookingPayment.bookingId());
			service.releaseSeatsOnPaymentFailure(bookingPayment.bookingId());
		}

	}

}
