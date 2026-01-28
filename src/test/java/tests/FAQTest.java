package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pom.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FAQTest extends BaseTest {

    @BeforeEach
    void setUpTest() {
        driver.get(MainPage.URL);
    }

    @Test
    void checkingAllQuestionsTexts() {
        MainPage page = new MainPage(driver);

        // Проверяем все 8 вопросов по индексам массива QUESTIONS
        assertEquals("Сколько это стоит? И как оплатить?",
                page.getQuestionText(0), "Текст первого вопроса не соответствует ожидаемому");
        assertEquals("Хочу сразу несколько самокатов! Так можно?",
                page.getQuestionText(1), "Текст второго вопроса не соответствует ожидаемому");
        assertEquals("Как рассчитывается время аренды?",
                page.getQuestionText(2), "Текст третьего вопроса не соответствует ожидаемому");
        assertEquals("Можно ли заказать самокат прямо на сегодня?",
                page.getQuestionText(3), "Текст четвертого вопроса не соответствует ожидаемому");
        assertEquals("Можно ли продлить заказ или вернуть самокат раньше?",
                page.getQuestionText(4), "Текст пятого вопроса не соответствует ожидаемому");
        assertEquals("Вы привозите зарядку вместе с самокатом?",
                page.getQuestionText(5), "Текст шестого вопроса не соответствует ожидаемому");
        assertEquals("Можно ли отменить заказ?",
                page.getQuestionText(6), "Текст седьмого вопроса не соответствует ожидаемому");
        // в реализации опечатка в слове "живу" - тест ожидаемо упадет в 2 браузерах, если исправить на "жизу" - тесты пройдут
        assertEquals("Я живу за МКАДом, привезёте?",
                page.getQuestionText(7), "Текст восьмого вопроса не соответствует ожидаемому");
    }
}




