import Endpoints.projectEndpoints;
import Pojo.CommonClasses.BookingDates;
import Pojo.RequestClasses.CreatTokenRequest;
import Pojo.RequestClasses.RequestbodyClass;
import Pojo.ResponseClasses.BaseClass;
import Pojo.ResponseClasses.CreateBookingResponse;
import Pojo.ResponseClasses.CreateTokenResponse;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateBookingTC extends BaseClass {

    CreateTokenResponse token;
    CreateBookingResponse createResponse;

    @BeforeMethod
    public void SetUp_BeforeUpdateBooking() {

        // Create Token Request
        CreatTokenRequest myCreateTokenRequest = new CreatTokenRequest();

        myCreateTokenRequest.setusername("admin");
        myCreateTokenRequest.setpassword("password123");

        token = given()
                .header("Content-Type", "application/json")
                .body(myCreateTokenRequest)

                .when()
                .post(projectEndpoints.Auth)

                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(CreateTokenResponse.class);

        // Create Booking Request

        BookingDates bookingDates = new BookingDates();

        bookingDates.setCheckin("2001-04-24");
        bookingDates.setCheckout("2010-01-01");

        RequestbodyClass bookingData = new RequestbodyClass();

        bookingData.setFirstname("yaro");
        bookingData.setLastname("Abozeid");
        bookingData.setTotalprice(5000);
        bookingData.setDepositpaid(true);
        bookingData.setBookingdates(bookingDates);
        bookingData.setAdditionalneeds("Breakfast");

        createResponse = given()
                .log().all()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(bookingData)

                .when()
                .post(projectEndpoints.Booking)

                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(CreateBookingResponse.class);
    }

    @Test
    public void UpdateBookingWithValidData() {

        BookingDates bookingDates = new BookingDates();

        bookingDates.setCheckin("2007-01-01");
        bookingDates.setCheckout("2016-01-01");

        RequestbodyClass bookingData = new RequestbodyClass();

        bookingData.setFirstname("Nano");
        bookingData.setLastname("Abozeid");
        bookingData.setTotalprice(400);
        bookingData.setDepositpaid(false);
        bookingData.setBookingdates(bookingDates);
        bookingData.setAdditionalneeds("Dinner");

        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token.gettoken())
                .body(bookingData)

                .when()
                .put(projectEndpoints.Booking + "/" + createResponse.getBookingid())

                .then()
                .log().all()
                .statusCode(200);
    }
}