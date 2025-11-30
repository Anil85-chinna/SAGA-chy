package com.seat.config.service;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static common.commonEvents.KafkaConfigProperties.SEAT_BOOKING_EVENTS_TOPIC;

@Configuration
public class KafkaConfiguration {

	@Bean
	public NewTopic createTransactionTopic() {
		return new NewTopic(SEAT_BOOKING_EVENTS_TOPIC, 3, (short) 1);
	}

}
