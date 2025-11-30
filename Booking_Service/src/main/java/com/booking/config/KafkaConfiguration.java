package com.booking.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static common.commonEvents.KafkaConfigProperties.MOVIE_BOOKING_EVENTS_TOPIC;

@Configuration
public class KafkaConfiguration {

	@Bean
	public NewTopic transcationTopic() {
		return new NewTopic(MOVIE_BOOKING_EVENTS_TOPIC, 3, (short) 1);

	}

}
