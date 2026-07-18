package ru.praktikum.scooter.steps;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.praktikum.scooter.models.Courier;
import ru.praktikum.scooter.models.CourierCredentials;
import static io.restassured.RestAssured.given;

public class CourierSteps {
    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @Step("Создание курьера")
    public static ValidatableResponse createCourier(Courier courier) {
        return given()
                .spec(getRequestSpec())
                .body(courier)
                .when()
                .post("/api/v1/courier")
                .then();
    }

    @Step("Авторизация курьера")
    public static ValidatableResponse loginCourier(CourierCredentials credentials) {
        return given()
                .spec(getRequestSpec())
                .body(credentials)
                .when()
                .post("/api/v1/courier/login")
                .then();
    }

    private static io.restassured.specification.RequestSpecification getRequestSpec() {
        return given().baseUri(BASE_URL).header("Content-Type", "application/json");
    }

    @Step("Удаление курьера")
    public static ValidatableResponse deleteCourier(Integer id) {
        return given()
                .spec(getRequestSpec())
                .body("{\"id\": " + id + "}")
                .when()
                .delete("/api/v1/courier/" + id)
                .then();
    }
}