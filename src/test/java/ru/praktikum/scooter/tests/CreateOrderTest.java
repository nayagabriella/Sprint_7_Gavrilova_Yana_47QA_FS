package ru.praktikum.scooter.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.praktikum.scooter.models.Order;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import static org.hamcrest.Matchers.notNullValue;
import static ru.praktikum.scooter.steps.OrderSteps.*;

@Epic("Тестирование API Самоката")
@Feature("Ручка создания заказа")
@RunWith(Parameterized.class)
public class CreateOrderTest {

    private List<String> color;
    private Integer orderTrack;

    public CreateOrderTest(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getData() {
        return Arrays.asList(new Object[][] {
                { Arrays.asList("BLACK") },
                { Arrays.asList("GREY") },
                { Arrays.asList("BLACK", "GREY") },
                { null }
        });
    }

    @After
    @io.qameta.allure.Step("Отмена заказа после теста")
    public void tearDown() {
        if (orderTrack != null) {
            cancelOrder(orderTrack);
        }
    }

    @Test
    @Story("Создание заказа с различными комбинациями цветов")
    @Description("Проверка создания заказа с параметром color")
    public void createOrder_withVariousColors_returnsTrack() {
        Order order = new Order("Иван", "Иванов", "Москва, ул. Ленина 1", "12", "+79999999999", 60, color);

        orderTrack = createOrder(order)
                .statusCode(201)
                .body("track", notNullValue())
                .extract().path("track");
    }
}