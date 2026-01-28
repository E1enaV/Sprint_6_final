package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import data.OrderForm;
import pom.MainPage;
import pom.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest extends BaseTest {

    @ParameterizedTest
    @MethodSource("getTestData")
    void checkOrderFlow(OrderForm form) {
        driver.get(MainPage.URL);
        MainPage page = new MainPage(driver);
        OrderPage orderPage;

        if (form.getIsTopButton())
            orderPage = page.clickButtonOrderAbove();
        else
            orderPage = page.clickButtonOrderBelow();

        // Заполняем формы и нажимаем на кнопку "Заказать"
        orderPage
                .setName(form.getName())
                .setSurname(form.getSurname())
                .setAddress(form.getAddress())
                .setMetroStation(form.getMetroStation())
                .setPhoneNumber(form.getPhoneNumber())
                .clickButtonNext()
                .setOrderDate(form.getOrderDate())
                .selectRentalPeriod(form.getRentalPeriod())
                .selectScooterColour(form.getScooterColour())
                .setOrderComment(form.getOrderComment())
                .clickButtonBy();

        // Проверяем попап "Хотите оформить заказ?"
        String firstPopup = orderPage.getTextInOrderModalHeader();
        assertEquals("Хотите оформить заказ?", firstPopup.trim(), "Неверный текст первого попапа");

        // Подтверждаем заказ кликом на кнопку "Да" в попапе "Хотите оформить заказ?"
        orderPage.clickButtonOrderYes();

        // Проверяем попап "Заказ оформлен"
        String finalResult = orderPage.getTextInOrderModalHeader();
        assertTrue(finalResult.contains("Заказ оформлен"), "Заказ не оформлен");
    }

    private static Stream<Arguments> getTestData() {
        return Stream.of(
                Arguments.of(new OrderForm("Екатерина", "Пупкина", "Ленина 78", "Чистые пруды",
                        "+79990000090", "10.02.2026", "двое суток", "серая безысходность", "Не звоните мне", true)),
                Arguments.of(new OrderForm("Иван", "Мартынов", "Бикбая 99", "Сокольники",
                        "+79277760000", "02.02.2026", "сутки", "чёрный жемчуг", "Привезите как можно быстрее", false))
        );
    }
}
