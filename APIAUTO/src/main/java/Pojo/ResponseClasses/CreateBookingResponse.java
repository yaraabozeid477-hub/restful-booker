package Pojo.ResponseClasses;

import Pojo.RequestClasses.CreateBookingRequest;

public class CreateBookingResponse {
    private int bookingid;
    private CreateBookingRequest Booking;

    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    public CreateBookingRequest getBooking() {
        return Booking;
    }

    public void setBooking(CreateBookingRequest booking) {
        Booking = booking;
    }
}