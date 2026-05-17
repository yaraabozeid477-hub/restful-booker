import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class MainClass {

    public static void main(String[] args) {
//
//        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
//
//        String requestBody = """
//                {
//                    "username": "admin",
//                    "password": "password123"
//                }
//                """;
//
//        given()
//                .header("Content-Type", "application/json")
//                .body(requestBody)
//                .when().post("/auth")
//                .then().log().all().statusCode(200);
//    }





        RestAssured.baseURI = "https://restful-booker.herokuapp.com";



        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body("{\n" +
                        "    \"firstname\" : \"Jim\",\n" +
                        "    \"lastname\" : \"Brown\",\n" +
                        "    \"totalprice\" : 111,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2018-01-01\",\n" +
                        "        \"checkout\" : \"2019-01-01\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")

                .when()
                .post("/booking")

                .then()
                .log().all()
                .statusCode(200);
    }
}
