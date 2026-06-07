package ru.practicum;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы первого шага
    private final By nameField = By.xpath(".//input[@placeholder='* Имя']");
    private final By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroField = By.xpath(".//input[@placeholder='* Станция метро']");
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Локаторы второго шага
    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodField = By.xpath(".//div[@class='Dropdown-control']");
    private final By rentalPeriodOption = By.xpath(".//div[@class='Dropdown-menu']/div[text()='сутки']");
    private final By blackColorCheckbox = By.id("black");
    private final By greyColorCheckbox = By.id("grey");
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    private final By confirmOrderButton = By.xpath(".//button[text()='Да']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    // Шаг 1: заполнение персональных данных
    public void fillPersonalInfo(String name, String surname, String address, String metro, String phone) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        // выбор станции метро
        driver.findElement(metroField).sendKeys(metro);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//div[@class='select-search__select']/div/button"))).click();
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    // Шаг 2: заполнение данных о заказе
    public void fillOrderDetails(String date, String color, String comment) {
        driver.findElement(dateField).sendKeys(date);
        // клик вне поля для закрытия календаря
        driver.findElement(rentalPeriodField).click();
        // выбор срока аренды – сутки (можно параметризовать)
        wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodOption)).click();

        if (color.equals("black")) {
            driver.findElement(blackColorCheckbox).click();
        } else if (color.equals("grey")) {
            driver.findElement(greyColorCheckbox).click();
        }

        if (comment != null && !comment.isEmpty()) {
            driver.findElement(commentField).sendKeys(comment);
        }

        driver.findElement(orderButton).click();
    }

    // Подтверждение заказа во всплывающем окне
    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton)).click();
    }

    // Проверка наличия сообщения об успешном создании заказа
    public boolean isOrderSuccessPopupDisplayed() {
        By successPopup = By.xpath(".//div[contains(@class, 'Order_ModalHeader') and text()='Заказ оформлен']");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successPopup)).isDisplayed();
    }
}