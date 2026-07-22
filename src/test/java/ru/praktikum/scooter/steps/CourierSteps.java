package ru.praktikum.scooter.steps;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.praktikum.scooter.models.Courier;
import ru.praktikum.scooter.models.CourierCredentials;
import ru.praktikum.scooter.utils.ApiConfig;
import ru.praktikum.scooter.utils.Endpoints;
import static io.restassured.RestAssured.given;

public class CourierSteps {

    @Step("Создание курьера")
    public static ValidatableResponse createCourier(Courier courier) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .body(courier)
                .when()
                .post(Endpoints.CREATE_COURIER)
                .then();
    }

    @Step("Авторизация курьера")
    public static ValidatableResponse loginCourier(CourierCredentials credentials) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .body(credentials)
                .when()
                .post(Endpoints.LOGIN_COURIER)
                .then();
    }

    @Step("Удаление курьера")
    public static ValidatableResponse deleteCourier(Integer id) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .body("{\"id\": " + id + "}")
                .when()
                .delete(Endpoints.DELETE_COURIER + id)
                .then();
    }
}