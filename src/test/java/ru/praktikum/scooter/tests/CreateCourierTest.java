package ru.praktikum.scooter.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum.scooter.models.Courier;
import ru.praktikum.scooter.models.CourierCredentials;
import ru.praktikum.scooter.steps.CourierSteps;
import ru.praktikum.scooter.utils.CourierDataGenerator;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static ru.praktikum.scooter.steps.CourierSteps.*;

@Epic("Тестирование API Самоката")
@Feature("Ручка создания курьера")
public class CreateCourierTest {

    private Courier courier;
    private Integer courierId;

    @Before
    public void setUp() {
        courier = CourierDataGenerator.getCourier();
        courierId = null;
    }

    @After
    @Step("Удаление тестовых данных")
    public void tearDown() {
        if (courierId != null) {
            CourierSteps.deleteCourier(courierId);
        }
    }


    @Test
    @Story("Успешное создание курьера")
    @Description("Проверка, что курьер успешно создается и возвращается ok: true")
    public void createCourier_success_returnsOkTrue() {

        createCourier(courier).statusCode(201).body("ok", is(true));

        CourierCredentials creds = new CourierCredentials(courier.getLogin(), courier.getPassword());
        courierId = loginCourier(creds).extract().path("id");  // ← Сохраняем id!
    }

    @Test
    @Story("Создание дубля курьера")
    @Description("Проверка, что нельзя создать двух курьеров с одинаковым логином")
    public void createDuplicateCourier_returnsConflict() {

        createCourier(courier).statusCode(201);

        CourierCredentials creds = new CourierCredentials(courier.getLogin(), courier.getPassword());
        courierId = loginCourier(creds).extract().path("id");

        createCourier(courier)
                .statusCode(409)
                .body("message", containsString("Этот логин уже используется"));
    }

    @Test
    @Story("Создание курьера без пароля")
    @Description("Проверка ошибки при отсутствии пароля")
    public void createCourierWithoutPassword_returnsBadRequest() {
        Courier courierNoPass = new Courier(courier.getLogin(), "", courier.getFirstName());
        createCourier(courierNoPass)
                .statusCode(400)
                .body("message", containsString("Недостаточно данных"));
    }

    @Test
    @Story("Создание курьера без логина")
    @Description("Проверка ошибки при отсутствии логина")
    public void createCourierWithoutLogin_returnsBadRequest() {
        Courier courierNoLogin = new Courier(null, courier.getPassword(), courier.getFirstName());
        createCourier(courierNoLogin)
                .statusCode(400)
                .body("message", containsString("Недостаточно данных"));
    }
}