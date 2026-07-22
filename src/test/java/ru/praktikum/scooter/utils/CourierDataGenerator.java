package ru.praktikum.scooter.utils;

import ru.praktikum.scooter.models.Courier;
import java.util.UUID;

public class CourierDataGenerator {
    public static Courier getCourier() {

        String uniqueLogin = "login_" + UUID.randomUUID().toString().substring(0, 8);
        return new Courier(uniqueLogin, "password123", "Иван");
    }
}