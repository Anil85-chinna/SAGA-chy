package common.events;

public record BookingPayment(String bookingId, boolean paymentCompleted, long amount) {

}
