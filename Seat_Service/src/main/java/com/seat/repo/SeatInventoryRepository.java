package com.seat.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seat.entity.SeatInventory;

public interface SeatInventoryRepository extends JpaRepository<SeatInventory, Long> {

	List<SeatInventory> findByShowIdAndSeatNumberIn(String showId, List<String> seatNumbers);

	List<SeatInventory> findByCurrentBookingId(String bookingId);
}