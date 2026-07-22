package ru.praktikum.scooter.steps;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.praktikum.scooter.models.Order;
import ru.praktikum.scooter.utils.ApiConfig;
import ru.praktikum.scooter.utils.Endpoints;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Создание заказа")
    public static ValidatableResponse createOrder(Order order) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .body(order)
                .when()
                .post(Endpoints.CREATE_ORDER)
                .then();
    }

    @Step("Получение списка заказов")
    public static ValidatableResponse getOrderList() {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .when()
                .get(Endpoints.GET_ORDERS)
                .then();
    }

    @Step("Отмена заказа")
    public static ValidatableResponse cancelOrder(Integer track) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .body("{\"track\": " + track + "}")
                .when()
                .put(Endpoints.CANCEL_ORDER)
                .then();
    }
}