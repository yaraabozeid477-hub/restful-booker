import Endpoints.projectEndpoints;
import Pojo.RequestClasses.CreatTokenRequest;
import Pojo.ResponseClasses.BaseClass;
import Pojo.ResponseClasses.CreateTokenResponse;
import builder.RequestBuilder;
import builder.ResponseBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateTokenTC extends BaseClass {

    @Test
    public void checkLoginWithValidCredentials_P() {

        CreatTokenRequest createTokenData = new CreatTokenRequest();

        createTokenData.setusername("admin");
        createTokenData.setpassword("password123");
        CreateTokenResponse myresopen =
        given().header("Content-Type", "application/json")
        .body(createTokenData)
        .when().post(projectEndpoints.Auth)
         .then().log().all().statusCode(200).
               extract().as(CreateTokenResponse.class);

        System.out.println(myresopen.gettoken());
    }

    @Test
    public void checkLoginWithInvalidCredentials_N() {

        CreatTokenRequest createTokenData = new CreatTokenRequest();

        createTokenData.setusername("admino");
        createTokenData.setpassword("password124");
Response MyResponse =
        given().spec(RequestBuilder.GetRequest())
                .body(createTokenData)
                .when().post(projectEndpoints.Auth)
                .then().log().all().spec(ResponseBuilder.GetResponse()).extract().response();
        JsonPath Js = MyResponse.jsonPath();
        System.out.println(Js.getString("reason"));
    }
}