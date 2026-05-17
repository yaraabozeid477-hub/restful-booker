package Pojo.ResponseClasses;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
    @BeforeMethod
    public void Setup(){
        RestAssured.baseURI="https://restful-booker.herokuapp.com";
    }
}
