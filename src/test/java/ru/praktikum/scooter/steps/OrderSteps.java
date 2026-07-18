package ru.praktikum.scooter.steps;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.praktikum.scooter.models.Order;
import static io.restassured.RestAssured.given;

public class OrderSteps {
    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @Step("Создание заказа")
    public static ValidatableResponse createOrder(Order order) {
        return given()
                .spec(getRequestSpec())
                .body(order)
                .when()
                .post("/api/v1/orders")
                .then();
    }

    @Step("Получение списка заказов")
    public static ValidatableResponse getOrderList() {
        return given()
                .spec(getRequestSpec())
                .when()
                .get("/api/v1/orders")
                .then();
    }

    @Step("Отмена заказа")
    public static ValidatableResponse cancelOrder(Integer track) {
        return given()
                .spec(getRequestSpec())
                .body("{\"track\": " + track + "}")
                .when()
                .put("/api/v1/orders/cancel")
                .then();
    }

    private static io.restassured.specification.RequestSpecification getRequestSpec() {
        return given().baseUri(BASE_URL).header("Content-Type", "application/json");
    }
}