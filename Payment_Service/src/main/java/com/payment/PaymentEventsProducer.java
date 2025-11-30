package com.payment;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import common.commonEvents.KafkaConfigProperties;
import common.events.BookingPayment;
import common.events.SeatReservedEvent;

@Component
@Slf4j
public class PaymentEventsProducer {

    private KafkaTemplate<String,Object> template;
    private static final Logger log = LoggerFactory.getLogger(PaymentEventsProducer.class);

    public PaymentEventsProducer(KafkaTemplate<String, Object> template) {
        this.template = template;
    }

    public void publishPaymentSuccessEvent(SeatReservedEvent event){
        log.info("Publishing payment success event ...");
        BookingPayment paymentEvent=new BookingPayment(event.bookingId(),true,event.amount());
        template
                .send(KafkaConfigProperties.PAYMENT_EVENTS_TOPIC, event.bookingId(),paymentEvent);

    }

    public void publishPaymentFailureEvent(SeatReservedEvent event){
        log.info("Publishing payment failure event ...");
        BookingPayment paymentEvent=new BookingPayment(event.bookingId(),false,event.amount());
        template
                .send(KafkaConfigProperties.PAYMENT_EVENTS_TOPIC, event.bookingId(),paymentEvent);

    }
}