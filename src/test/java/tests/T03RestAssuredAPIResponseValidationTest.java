package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.equalTo;

public class T03RestAssuredAPIResponseValidationTest {
    /*
    API Endpoint:
    https://fakerestapi.azurewebsites.net/api/v1/Users
    Objective: Validate API response headers and status
    Test Requirements:
    * Send GET request to the endpoint
    * Validate response status code
    * Validate response headers
    * Verify server information
    Expected Assertions:
    * Status code is 200
    * Content-Type is "application/json"
    * Server header contains "Kestrel"
    * Transfer-Encoding is "chunked"
     */

    public static void main(String[] args) {

     Response response = RestAssured.get(" https://fakerestapi.azurewebsites.net/api/v1/Users");
        response.then().assertThat().statusCode(200);
        response.then().assertThat().header("Content-Type",containsString("application/json") );
        response.then().assertThat().header("Server", equalTo("Kestrel"));
        response.then().assertThat().header("Transfer-Encoding",containsString("chunked"));

    }
}