package tests.Code;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class oneday {

    @Test
    public void getUsers() {

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("/users");

        System.out.println("Status Code: " + response.getStatusCode());

        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        response.then().statusCode(200);
    }
}