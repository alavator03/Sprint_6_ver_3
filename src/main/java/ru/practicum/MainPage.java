package ru.practicum;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы элементов (с комментариями)
    // Кнопка принятия cookies
    private final By cookieButton = By.id("rcc-confirm-button");

    // Верхняя кнопка "Заказать"
    private final By topOrderButton = By.xpath(".//button[@class='Button_Button__ra12g']");

    // Нижняя кнопка "Заказать"
    private final By bottomOrderButton = By.xpath(".//div[@class='Home_FinishButton__1_cWm']/button");

    // Заголовок раздела "Вопросы о важном"
    private final By faqHeader = By.xpath(".//div[text()='Вопросы о важном']");

    // Массив локаторов для каждого вопроса (стрелочки)
    // Вопрос 0
    private final By question0 = By.id("accordion__heading-0");
    // Вопрос 1
    private final By question1 = By.id("accordion__heading-1");
    // Вопрос 2
    private final By question2 = By.id("accordion__heading-2");
    // Вопрос 3
    private final By question3 = By.id("accordion__heading-3");
    // Вопрос 4
    private final By question4 = By.id("accordion__heading-4");
    // Вопрос 5
    private final By question5 = By.id("accordion__heading-5");
    // Вопрос 6
    private final By question6 = By.id("accordion__heading-6");
    // Вопрос 7
    private final By question7 = By.id("accordion__heading-7");

    // Массив локаторов для ответов (текст, который появляется)
    private final By answer0 = By.xpath(".//div[@id='accordion__panel-0']/p");
    private final By answer1 = By.xpath(".//div[@id='accordion__panel-1']/p");
    private final By answer2 = By.xpath(".//div[@id='accordion__panel-2']/p");
    private final By answer3 = By.xpath(".//div[@id='accordion__panel-3']/p");
    private final By answer4 = By.xpath(".//div[@id='accordion__panel-4']/p");
    private final By answer5 = By.xpath(".//div[@id='accordion__panel-5']/p");
    private final By answer6 = By.xpath(".//div[@id='accordion__panel-6']/p");
    private final By answer7 = By.xpath(".//div[@id='accordion__panel-7']/p");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    // Открыть главную страницу
    public void open() {
        driver.get("https://qa-scooter.education-services.ru/");
        waitForPageLoad();
    }

    // Принять cookies, если баннер появился
    public void acceptCookies() {
        if (driver.findElements(cookieButton).size() > 0) {
            driver.findElement(cookieButton).click();
        }
    }

    // Ожидание полной загрузки страницы (простой скролл до низа)
    private void waitForPageLoad() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        js.executeScript("window.scrollTo(0, 0)");
    }

    // Клик по вопросу с заданным индексом (0..7)
    public void clickQuestion(int index) {
        By questionLocator = getQuestionLocator(index);
        wait.until(ExpectedConditions.elementToBeClickable(questionLocator)).click();
    }

    // Получить текст ответа после клика
    public String getAnswerText(int index) {
        By answerLocator = getAnswerLocator(index);
        wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        return driver.findElement(answerLocator).getText();
    }

    // Клик по верхней кнопке "Заказать"
    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    // Клик по нижней кнопке "Заказать"
    public void clickBottomOrderButton() {
        // Прокрутить до нижней кнопки
        WebElement element = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    // Вспомогательные методы получения локаторов
    private By getQuestionLocator(int index) {
        switch (index) {
            case 0: return question0;
            case 1: return question1;
            case 2: return question2;
            case 3: return question3;
            case 4: return question4;
            case 5: return question5;
            case 6: return question6;
            case 7: return question7;
            default: throw new IllegalArgumentException("Некорректный индекс вопроса: " + index);
        }
    }

    private By getAnswerLocator(int index) {
        switch (index) {
            case 0: return answer0;
            case 1: return answer1;
            case 2: return answer2;
            case 3: return answer3;
            case 4: return answer4;
            case 5: return answer5;
            case 6: return answer6;
            case 7: return answer7;
            default: throw new IllegalArgumentException("Некорректный индекс ответа: " + index);
        }
    }
}