package ru.practicum;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ImportantQuestionsTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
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
            "0, Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "1, Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов.",
            "2, Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда самокат будет доставлен курьером. Если привезли раньше, мы всё равно ждём наступления 8 мая.",
            "3, Только начиная с завтрашнего дня. Но скоро станем более гибкими.",
            "4, Если забыли пароль — используйте кнопку «Восстановить пароль» на странице входа. Система пришлет вам инструкции на почту.",
            "5, Да, обязательно. Все самокаты перед выдачей проходят тщательную проверку. Вы можете быть уверены в их исправности.",
            "6, Да, мы подключили к самокатам систему Антикрад. Если самокат угоняют, мы сразу это видим и блокируем.",
            "7, Да, самокат привезут в ваш район. Адрес нужно указать при оформлении заказа."
    })
    public void faqQuestionShouldDisplayCorrectAnswer(int questionIndex, String expectedAnswer) {
        // Клик по вопросу
        mainPage.clickQuestion(questionIndex);
        // Получаем текст ответа
        String actualAnswer = mainPage.getAnswerText(questionIndex);
        // Сравниваем
        assertEquals(expectedAnswer, actualAnswer);
    }
}