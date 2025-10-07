package com.reqres.api;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.BeforeClass;
import com.reqres.api.utils.ConfigReader;

public class BaseApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigReader.get("base.uri");
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    protected String getApiKey() {
        return ConfigReader.get("api.key");
    }
}
