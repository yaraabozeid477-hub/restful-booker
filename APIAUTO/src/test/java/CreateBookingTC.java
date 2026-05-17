import Endpoints.projectEndpoints;
import Pojo.CommonClasses.BookingDates;
import Pojo.RequestClasses.CreateBookingRequest;
import Pojo.ResponseClasses.BaseClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateBookingTC extends BaseClass {

    @Test
    public void CreateBookingWithValidData() {

        CreateBookingRequest BookingData = new CreateBookingRequest();

        BookingData.setFirstname("yaro");
        BookingData.setLastname("Abozeid");
        BookingData.setTotalprice(5000);
        BookingData.setDepositpaid(true);

        BookingDates bookingDates = new BookingDates();
        bookingDates.setCheckin("2001-04-24");
         bookingDates.setCheckout("2010-01-01");
        BookingData.setBookingdates(bookingDates);
        BookingData.setAdditionalneeds("Breakfast");

        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(BookingData)
                .when()
                .post(projectEndpoints.Booking)
                .then().log().all().statusCode(200);
    }
}
