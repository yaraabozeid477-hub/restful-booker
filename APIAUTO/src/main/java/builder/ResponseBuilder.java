package builder;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponseBuilder {
    public static ResponseSpecification GetResponse(){
        return new ResponseSpecBuilder().expectStatusCode(200)
                .expectContentType("application/json")
                .build();
    }
}