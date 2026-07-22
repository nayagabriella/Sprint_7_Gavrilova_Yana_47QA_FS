package ru.praktikum.scooter.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.apache.http.HttpStatus;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum.scooter.models.Courier;
import ru.praktikum.scooter.models.CourierCredentials;
import ru.praktikum.scooter.utils.CourierDataGenerator;
import static org.hamcrest.Matchers.*;
import static ru.praktikum.scooter.steps.CourierSteps.*;

@Epic("Тестирование API Самоката")
@Feature("Ручка создания курьера")
public class CreateCourierTest {

    private Courier courier;
    private Integer courierId;
    private boolean isCourierCreated;

    @Before
    public void setUp() {
        courier = CourierDataGenerator.getCourier();
        courierId = null;
        isCourierCreated = false;
    }

    @After
    @Step("Удаление тестовых данных")
    public void tearDown() {
        if (isCourierCreated && courierId == null) {
            CourierCredentials creds = new CourierCredentials(courier.getLogin(), courier.getPassword());
            courierId = loginCourier(creds).extract().path("id");
        }
        if (courierId != null) {
            deleteCourier(courierId);
        }
    }

    @Test
    @Story("Успешное создание курьера")
    @Description("Проверка, что курьер успешно создается и возвращается ok true")
    public void createCourierSuccessReturnsOkTrue() {
        createCourier(courier)
                .statusCode(HttpStatus.SC_CREATED)
                .body("ok", is(true));
        isCourierCreated = true;
    }

    @Test
    @Story("Создание дубля курьера")
    @Description("Проверка, что нельзя создать двух курьеров с одинаковым логином")
    public void createDuplicateCourierReturnsConflict() {
        createCourier(courier).statusCode(HttpStatus.SC_CREATED);
        isCourierCreated = true;

        createCourier(courier)
                .statusCode(HttpStatus.SC_CONFLICT)
                .body("message", containsString("Этот логин уже используется"));
    }

    @Test
    @Story("Создание курьера без пароля")
    @Description("Проверка ошибки при отсутствии пароля")
    public void createCourierWithoutPasswordReturnsBadRequest() {
        Courier courierNoPass = new Courier(courier.getLogin(), "", courier.getFirstName());
        createCourier(courierNoPass)
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body("message", containsString("Недостаточно данных"));
    }

    @Test
    @Story("Создание курьера без логина")
    @Description("Проверка ошибки при отсутствии логина")
    public void createCourierWithoutLoginReturnsBadRequest() {
        Courier courierNoLogin = new Courier("", courier.getPassword(), courier.getFirstName());
        createCourier(courierNoLogin)
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .body("message", containsString("Недостаточно данных"));
    }
}