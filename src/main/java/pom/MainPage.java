package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage extends BasePage {

    // URL главной страницы
    public static final String URL = "https://qa-scooter.praktikum-services.ru/";

    // Кнопка "Заказать" в хедере
    private final By makeOrderButtonAbove = By.cssSelector(".Button_Button__ra12g");

    // Кнопка "Заказать" внизу страницы (после блока "Как это работает")
    private final By makeOrderButtonBelow = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");

    // Кнопка, убирающая cookie
    private final By cookieButtonClose = By.className("App_CookieButton__3cvqF");

    // Вопросы FAQ
    private final By[] QUESTIONS = {
            By.id("accordion__heading-0"), // Сколько это стоит? И как оплатить?
            By.id("accordion__heading-1"), // Хочу сразу несколько самокатов! Так можно?
            By.id("accordion__heading-2"), // Как рассчитывается время аренды?
            By.id("accordion__heading-3"), // Можно ли заказать самокат прямо на сегодня?
            By.id("accordion__heading-4"), // Можно ли продлить заказ или вернуть самокат раньше?
            By.id("accordion__heading-5"), // Вы привозите зарядку вместе с самокатом?
            By.id("accordion__heading-6"), // Можно ли отменить заказ?
            By.id("accordion__heading-7")  // Я живу за МКАДом, привезёте?
    };

    public MainPage(WebDriver driver) {
        super(driver);
    }

    // Нажимаем на кнопку "Заказать" в хедере
    public OrderPage clickButtonOrderAbove() {
        driver.findElement(makeOrderButtonAbove).click();
        return new OrderPage(driver);
    }

    // Убираем cookie
    public void cookieButtonCloseClick(){
        WebElement cookieButton = driver.findElement(cookieButtonClose);
        if (cookieButton.isDisplayed()){
            cookieButton.click();
        }
    }

    // Нажимаем на кнопку "Заказать" внизу страницы (после блока "Как это работает")
    public OrderPage clickButtonOrderBelow() {
        cookieButtonCloseClick();
        WebElement element = driver.findElement(makeOrderButtonBelow);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        sleep(1000);
        element.click();
        return new OrderPage(driver);
    }

    public String getQuestionText(int index) {
        WebElement element = driver.findElement(QUESTIONS[index]);
        scrollTo(element);
        return element.getText();
    }

    private void scrollTo(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

