package com.booking.entity;

import java.time.Instant;
import java.util.List;

import org.apache.logging.log4j.CloseableThreadContext.Instance;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Booking {
	@Id
	private Long Id;

	private String bookingCode;
	private String showId;
	@ElementCollection
	private List<String> seatIds;

	private String userID;
	private String status;
	private long amount;
	private Instant createdAt;
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
	public String getBookingCode() {
		return bookingCode;
	}
	public void setBookingCode(String bookingCode) {
		this.bookingCode = bookingCode;
	}
	public String getShowId() {
		return showId;
	}
	public void setShowId(String showId) {
		this.showId = showId;
	}
	public List<String> getSeatIds() {
		return seatIds;
	}
	public void setSeatIds(List<String> seatIds) {
		this.seatIds = seatIds;
	}
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public long getAmount() {
		return amount;
	}
	public void setAmount(long amount) {
		this.amount = amount;
	}
	public Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Instant instant) {
		this.createdAt = instant;
	}
	public Booking(Long id, String bookingCode, String showId, List<String> seatIds, String userID, String status,
			long amount, Instant createdAt) {
		super();
		Id = id;
		this.bookingCode = bookingCode;
		this.showId = showId;
		this.seatIds = seatIds;
		this.userID = userID;
		this.status = status;
		this.amount = amount;
		this.createdAt = createdAt;
	}
	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}

}
