package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pom.MainPage;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FAQTest extends BaseTest {

    @ParameterizedTest(name = "FAQ вопрос #{0}: {1}")
    @MethodSource("getFaqTestData")
    void checkAllFaqQuestions(int index, String expectedQuestion) {

        driver.get(MainPage.URL);
        MainPage page = new MainPage(driver);

        String actualQuestion = page.getQuestionText(index);
        assertEquals(expectedQuestion, actualQuestion.trim(),
                String.format("Вопрос FAQ #%d не соответствует ожидаемому тексту", index));
    }

    private static Stream<Arguments> getFaqTestData() {
        return Stream.of(
                Arguments.of(0, "Сколько это стоит? И как оплатить?"),
                Arguments.of(1, "Хочу сразу несколько самокатов! Так можно?"),
                Arguments.of(2, "Как рассчитывается время аренды?"),
                Arguments.of(3, "Можно ли заказать самокат прямо на сегодня?"),
                Arguments.of(4, "Можно ли продлить заказ или вернуть самокат раньше?"),
                Arguments.of(5, "Вы привозите зарядку вместе с самокатом?"),
                Arguments.of(6, "Можно ли отменить заказ?"),
                Arguments.of(7, "Я живу за МКАДом, привезёте?")
        );
    }
}





