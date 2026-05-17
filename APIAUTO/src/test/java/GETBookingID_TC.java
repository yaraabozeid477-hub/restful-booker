import Endpoints.projectEndpoints;
import Pojo.ResponseClasses.BaseClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GETBookingID_TC  extends BaseClass {
    @Test
    public void CheckBookingIDisObtained(){
    given().
    when().get(projectEndpoints.Booking)
            .then().log().all().statusCode(200);
    }

}
