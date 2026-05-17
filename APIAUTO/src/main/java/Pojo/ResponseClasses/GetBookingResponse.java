package Pojo.ResponseClasses;

import java.util.List;
import Pojo.CommonClasses.BookingID;

public class GetBookingResponse {

    private List<BookingID> booking;

    public List<BookingID> getBooking() {
        return booking;
    }

    public void setBooking(List<BookingID> booking) {
        this.booking = booking;
    }
}