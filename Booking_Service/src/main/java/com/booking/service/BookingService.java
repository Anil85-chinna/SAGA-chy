package com.booking.service;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.booking.entity.Booking;
import com.booking.messaging.BookingEventProducer;
import com.booking.repo.BookingRepo;
import com.booking.utils_mappers.BookingRequestToEntityMapper;
import com.booking.utils_mappers.EntityToBookingResponseMapper;

import common.events.BookingCreatedEvents;
import common.request.BookingRequest;
import common.response.BookingResponse;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BookingService {

	@Autowired
	private BookingRepo bookingRepo;
	@Autowired
	private BookingEventProducer bookingEventPRoducer;

	final org.slf4j.Logger log = LoggerFactory.getLogger(BookingEventProducer.class);

	public BookingResponse bookSeats(BookingRequest bookingRequest) {

		log.info("intiated seat booking with booking id{}  for show {} ", bookingRequest.userId(),
				bookingRequest.showId());
		Booking reservedBooking = BookingRequestToEntityMapper.Map(bookingRequest);

		// saving in booking repo
		Booking savedBookingRecord = bookingRepo.save(reservedBooking);

		// publishing booking created event
		BookingCreatedEvents eventIsCreated = buildBookingCreateEvents(savedBookingRecord);

		var response = EntityToBookingResponseMapper.map(savedBookingRecord);
		log.info("Seats confirmed with reservation id {}", response.reservationId());
		return response;
	}

	private BookingCreatedEvents buildBookingCreateEvents(Booking savedReservation) {
		return new BookingCreatedEvents(savedReservation.getBookingCode(), savedReservation.getUserID(),
				savedReservation.getShowId(), savedReservation.getSeatIds(), savedReservation.getAmount());
	}

	public void handleBookingOnSeatReservationFailure(String bookingId) {
		log.info("BookingService:: Handling booking failure for bookingId {}", bookingId);
		var bookingDetails = bookingRepo.findByBookingCode(bookingId);
		if (bookingDetails != null) {
			bookingDetails.setStatus("FAILED");
			bookingRepo.save(bookingDetails);
			log.info("BookingService:: Booking marked as FAILED for bookingId {}", bookingId);
		} else {
			log.warn("BookingService:: No booking found with bookingId {}", bookingId);
		}
	}

}
