package ru.praktikum.scooter.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.Test;
import static org.hamcrest.Matchers.notNullValue;
import static ru.praktikum.scooter.steps.OrderSteps.getOrderList;

@Epic("Тестирование API Самоката")
@Feature("Ручка получения списка заказов")
public class GetOrdersTest {

    @Test
    @Story("Получение списка заказов")
    @Description("Проверка, что в теле ответа возвращается список заказов")
    public void getOrderList_returnsOrdersArray() {
        getOrderList()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}