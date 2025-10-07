package com.reqres.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

public class LoginApiTests {

    String BASE_URL = "https://reqres.in/api/login";

    @Test
    public void testPositiveLogin() {
        String payload = "{ \"email\": \"test@gmail.com\", \"password\": \"test\" }";

        RestAssured
            .given()
                .contentType(ContentType.JSON)
                .body(payload)
            .when()
                .post(BASE_URL)
            .then()
                .statusCode(200)
                .body("token", notNullValue());
    }

    @Test
    public void testNegativeLogin_MissingPassword() {
        String payload = "{ \"email\": \"test@gmail.com\" }";

        RestAssured
            .given()
                .contentType(ContentType.JSON)
                .body(payload)
            .when()
                .post(BASE_URL)
            .then()
                .statusCode(400)
                .body("error", equalTo("Missing password"));
    }

    @Test
    public void testNegativeLogin_InvalidEmail() {
        String payload = "{ \"email\": \"invalid@gmail.com\", \"password\": \"test\" }";

        RestAssured
            .given()
                .contentType(ContentType.JSON)
                .body(payload)
            .when()
                .post(BASE_URL)
            .then()
                .statusCode(400)
                .body("error", equalTo("user not found"));
    }
}
