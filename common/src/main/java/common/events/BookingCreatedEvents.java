package common.events;

import java.util.List;

public record BookingCreatedEvents(String bookingId, String userId, String showId, List<String> seatIds, long amount) {

}
