package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class OrderPage extends BasePage {

    // Поле "Имя"
    private final By inputName = By.xpath(".//input[@placeholder='* Имя']");

    // Поле "Фамилия"
    private final By inputSurname = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле "Адрес"
    private final By inputAddress = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Выпадающий список "Станция метро"
    private final By inputMetroStation = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле "Телефон"
    private final By inputPhone = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее"
    private final By buttonNext = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    // Поле "Когда привезти самокат"
    private final By inputOrderDate = By.xpath(".//div[@class ='react-datepicker__input-container']/input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN']");

    // Выпадающий список "Срок аренды"
    private final By dropdownOrderPeriod = By.className("Dropdown-control");

    // Элемент в выпадающем списке "Срок аренды"
    private final By elementDropdownOrderPeriod = By.xpath(".//div[text() ='двое суток']");

    // Чекбокс "чёрный жемчуг"
    private final By checkBoxBlack = By.id("black");

    // Чекбокс "серая безысходность"
    private final By checkBoxGrey = By.id("grey");

    // Поле "Комментарий"
    private final By inputComment = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать"
    private final By buttonBuy = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");

    // Кнопка "Да" (кнопка не работает в Google Chrome - ожидаемый баг)
    private final By buttonOrderYes = By.xpath("//*[@class='Order_Modal__YZ-d3']//button[contains(text(),'Да')]");

    // Модальное окно успеха "Заказ оформлен"
    private final By orderModalHeader = By.xpath(".//div[@class='Order_ModalHeader__3FDaJ']");


    public OrderPage (WebDriver driver){
        super(driver);
    }

    // Заполняем поле "Имя"
    public OrderPage setName(String name){
        driver.findElement(inputName).sendKeys(name);
        return this;
    }

    // Заполняем поле "Фамилия"
    public OrderPage setSurname(String surname){
        driver.findElement(inputSurname).sendKeys(surname);
        return this;
    }

    // Заполняем поле "Адрес"
    public OrderPage setAddress(String address){
        driver.findElement(inputAddress).sendKeys(address);
        return this;
    }

    // Заполняем поле "Станция метро"
    public OrderPage setMetroStation(String metroStation){
        driver.findElement(inputMetroStation).sendKeys(metroStation + Keys.ARROW_DOWN + Keys.ENTER);
        return this;
    }

    // Заполняем поле "Телефон"
    public OrderPage setPhoneNumber(String phoneNumber){
        driver.findElement(inputPhone).sendKeys(phoneNumber);
        return this;
    }

    // Нажимаем на кнопку "Далее"
    public OrderPage clickButtonNext(){
        driver.findElement(buttonNext).click();
        return this;
    }
    // Выбираем дату доставки самоката
    public OrderPage  setOrderDate(String orderDate) {
        driver.findElement(inputOrderDate).sendKeys(orderDate + Keys.ARROW_DOWN + Keys.ENTER);
        return this;
    }

    // Указываем срок аренды
    public OrderPage selectRentalPeriod(String rentalPeriod) {
        driver.findElement(dropdownOrderPeriod).click();
        By periodOption = By.xpath(".//div[text()='" + rentalPeriod + "']");
        driver.findElement(periodOption).click();
        return this;
    }

    // Выбираем цвет самокта
    public OrderPage selectScooterColour(String scooterColour){
        if ("серая безысходность".equals(scooterColour)) {
            driver.findElement(checkBoxGrey).click();
        } else {
            driver.findElement(checkBoxBlack).click();
        }
        return this;
    }

    // Заполняем поле "Комментарий"
    public OrderPage setOrderComment(String orderComment) {
        driver.findElement(inputComment).sendKeys(orderComment);
        return this;
    }

    // Нажимаем на кнопку "Заказать"
    public void clickButtonBy() {
        driver.findElement(buttonBuy).click();
    }

    // Подтверждаем заказ кликом на кнопку "Да" в попапе "Хотите оформить заказ?"
    public void clickButtonOrderYes() {
        driver.findElement(buttonOrderYes).click();
    }
    // Проверяем отображение попапа "Заказ оформлен"
    public String getTextInOrderModalHeader (){
        return  driver.findElement(orderModalHeader).getText();
    }
}