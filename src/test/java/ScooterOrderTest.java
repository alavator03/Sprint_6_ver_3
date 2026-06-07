package ru.practicum;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ScooterOrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.open();
        mainPage.acceptCookies();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @CsvSource({
            // Набор 1, верхняя кнопка
            "top, Иван, Петров, ул. Ленина 1, Сокольники, +79991234567, 08.06.2026, black, Позвоните за 5 минут",
            // Набор 2, верхняя кнопка
            "top, Мария, Сидорова, пр. Мира 10, Комсомольская, +79876543210, 10.06.2026, grey, Домофон не работает",
            // Набор 1, нижняя кнопка
            "bottom, Алексей, Смирнов, ул. Гагарина 5, Кропоткинская, +79101234567, 12.06.2026, black, Жду курьера у подъезда",
            // Набор 2, нижняя кнопка
            "bottom, Елена, Кузнецова, б-р Рокоссовского 15, Сокол, +79251234567, 14.06.2026, grey, Оставьте у двери"
    })
    public void orderScooterPositiveFlow(String buttonLocation, String name, String surname, String address,
                                         String metro, String phone, String date, String color, String comment) {
        // Нажатие на кнопку заказа (вверху или внизу)
        if (buttonLocation.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // Заполнение формы заказа
        orderPage.fillPersonalInfo(name, surname, address, metro, phone);
        orderPage.fillOrderDetails(date, color, comment);
        orderPage.confirmOrder();

        // Проверка, что появилось окно об успешном создании заказа
        assertTrue(orderPage.isOrderSuccessPopupDisplayed(), "Окно успешного заказа не появилось");
    }
}