package com.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.booking.service.BookingService;

import common.request.BookingRequest;
import common.response.BookingResponse;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("booking/api")
public class BookingController {

	@Autowired
	private BookingService bookingsService;

	@PostMapping("bookSeats")
	public ResponseEntity<BookingResponse> bookingSeats(@RequestBody BookingRequest bookingRequest) {
		System.out.println(bookingRequest.showId());
		System.out.println(bookingRequest.amount());
		BookingResponse response = bookingsService.bookSeats(bookingRequest);
		return ResponseEntity.ok(response);

	}

}
