package ru.praktikum.scooter.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum.scooter.models.Courier;
import ru.praktikum.scooter.models.CourierCredentials;
import ru.praktikum.scooter.utils.CourierDataGenerator;
import static org.hamcrest.Matchers.*;
import static ru.praktikum.scooter.steps.CourierSteps.*;

@Epic("Тестирование API Самоката")
@Feature("Ручка логина курьера")
public class LoginCourierTest {

    private Courier validCourier;
    private CourierCredentials validCreds;
    private Integer courierId;

    @Before
    public void setUp() {
        validCourier = CourierDataGenerator.getCourier();
        createCourier(validCourier).statusCode(201);
        validCreds = new CourierCredentials(validCourier.getLogin(), validCourier.getPassword());
        courierId = null;
    }

    @After
    @io.qameta.allure.Step("Удаление тестовых данных")
    public void tearDown() {
        if (courierId != null) {
            deleteCourier(courierId);
        }
    }


    @Test
    @Story("Успешная авторизация")
    @Description("Проверка, что при успешном логине возвращается id")
    public void login_success_returnsId() {
        courierId = loginCourier(validCreds)
                .statusCode(200)
                .body("id", notNullValue())
                .extract().path("id");
    }

    @Test
    @Story("Авторизация без логина")
    @Description("Проверка ошибки при отсутствии логина")
    public void loginWithoutLogin_returnsBadRequest() {
        CourierCredentials creds = new CourierCredentials("", validCourier.getPassword());
        loginCourier(creds)
                .statusCode(400)
                .body("message", containsString("Недостаточно данных"));
    }

    @Test
    @Story("Авторизация без пароля")
    @Description("Проверка ошибки при отсутствии пароля")
    public void loginWithoutPassword_returnsBadRequest() {
        CourierCredentials creds = new CourierCredentials(validCourier.getLogin(), "");
        loginCourier(creds)
                .statusCode(400)
                .body("message", containsString("Недостаточно данных"));
    }

    @Test
    @Story("Авторизация с неверными данными")
    @Description("Проверка ошибки при вводе несуществующего пользователя")
    public void loginWithNonExistentUser_returnsNotFound() {
        CourierCredentials fakeCreds = new CourierCredentials("fakeLogin", "fakePassword");
        loginCourier(fakeCreds)
                .statusCode(404)
                .body("message", containsString("Учетная запись не найдена"));
    }
}