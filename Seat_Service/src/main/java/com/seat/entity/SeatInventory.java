package com.seat.entity;
import java.time.LocalDateTime;

import com.seat.config.util_Mappers.SeatStatus;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "seat_inventory")
@Builder
public class SeatInventory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String theaterId;
	private String showId;
	private String seatNumber;
	private String screenId;

	@Enumerated(EnumType.STRING)
	private SeatStatus status; // AVAILABLE, LOCKED, RESERVED

	private String currentBookingId; // if seat is locked/reserved for booking

	private LocalDateTime lastUpdated;

	@PrePersist
	@PreUpdate
	public void onUpdate() {
		lastUpdated = LocalDateTime.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTheaterId() {
		return theaterId;
	}

	public SeatInventory() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SeatInventory(Long id, String theaterId, String showId, String seatNumber, String screenId,
			SeatStatus status, String currentBookingId, LocalDateTime lastUpdated) {
		super();
		this.id = id;
		this.theaterId = theaterId;
		this.showId = showId;
		this.seatNumber = seatNumber;
		this.screenId = screenId;
		this.status = status;
		this.currentBookingId = currentBookingId;
		this.lastUpdated = lastUpdated;
	}

	public void setTheaterId(String theaterId) {
		this.theaterId = theaterId;
	}

	public String getShowId() {
		return showId;
	}

	public void setShowId(String showId) {
		this.showId = showId;
	}

	public String getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}

	public String getScreenId() {
		return screenId;
	}

	public void setScreenId(String screenId) {
		this.screenId = screenId;
	}

	public SeatStatus getStatus() {
		return status;
	}

	public void setStatus(SeatStatus status) {
		this.status = status;
	}

	public String getCurrentBookingId() {
		return currentBookingId;
	}

	public void setCurrentBookingId(String currentBookingId) {
		this.currentBookingId = currentBookingId;
	}

	public LocalDateTime getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}
}