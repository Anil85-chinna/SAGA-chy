package com.seat.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.seat.config.util_Mappers.SeatStatus;
import com.seat.entity.SeatInventory;
import com.seat.messing.SeatReserveProducer;
import com.seat.repo.SeatInventoryRepository;

import common.events.BookingCreatedEvents;
import common.events.SeatReservedEvent;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class SeatInventoryService {
	private static final Logger log = LoggerFactory.getLogger(SeatInventoryService.class);

	private SeatInventoryRepository seatRepo;
	private final SeatReserveProducer seatReserveProducer;

	public SeatInventoryService(SeatInventoryRepository seatInventoryRepository,
			SeatReserveProducer seatReserveProducer) {
		this.seatReserveProducer = seatReserveProducer;
		this.seatRepo = seatInventoryRepository;
	}

	// Add service methods to manage seat inventory
	public void handleBooking(BookingCreatedEvents event) {
		log.info("SeatInventoryService:: Processing bookingCreated for bookingId {}", event.bookingId());

		// Fetch seat inventories for the given show and seat numbers
		List<SeatInventory> seats = seatRepo.findByShowIdAndSeatNumberIn(event.showId(), event.seatIds());

		// Check if all seats are available
		boolean allAvailable = seats.stream().allMatch(s -> s.getStatus() == SeatStatus.AVAILABLE);
		if (allAvailable) {
			// Update seat status to LOCKED and set current booking ID
			seats.forEach(s -> {
				s.setStatus(SeatStatus.LOCKED);
				s.setCurrentBookingId(event.bookingId());
			});
			seatRepo.saveAll(seats);
			// Publish seat reserved event
			seatReserveProducer
					.publishSeatReserveEvents(new SeatReservedEvent(event.bookingId(), true, event.amount()));
			log.info("SeatInventoryService:: Seats locked successfully for bookingId {}", event.bookingId());
		} else {
			log.warn("SeatInventoryService:: Seat locking failed for bookingId {}. Some seats are not available.",
					event.bookingId());
			// Publish seat reserved event with failure
			seatReserveProducer
					.publishSeatReserveEvents(new SeatReservedEvent(event.bookingId(), false, event.amount()));
		}
	}

	public void releaseSeatsOnPaymentFailure(String bookingId) {
		log.info("SeatInventoryService:: Releasing seats for bookingId {}", bookingId);

		List<SeatInventory> bookingSeats = seatRepo.findByCurrentBookingId(bookingId);

		bookingSeats.forEach(s -> {
			s.setStatus(SeatStatus.AVAILABLE);
			s.setCurrentBookingId(null);
		});

		seatRepo.saveAll(bookingSeats);
		log.info("SeatInventoryService:: Seats released successfully for bookingId {}", bookingId);

		// send failed event to downstream (booking-service)

		seatReserveProducer.publishSeatReserveEvents(new SeatReservedEvent(bookingId, false, 0));
	}
}
