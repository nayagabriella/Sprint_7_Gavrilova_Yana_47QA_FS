package ru.praktikum.scooter.utils;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiConfig {
    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    public static RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json");
    }
}
