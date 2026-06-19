import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class task3_4 {
    private static WebDriver driver;
    private static WebDriverWait wait;

    private static data_task1 data_task1() {
        return new data_task1(
                "@",
                "123"
        );
    }

    @BeforeAll
    static void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        new pageAuth(driver).open();new pageAuth(driver).open();
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) driver.quit();
    }

    //поиск по тегу и одному классу
    private static final By EMAIL_FIELD = By.cssSelector("input.form-input");
    //поиск по id
    private static final By PASSWORD_FIELD = By.cssSelector("#password");
    //поиск по тегу / класс
    private static final By SUBMIT_BUTTON = By.cssSelector("button.form-submit");
    //поиск по тегу / класс / id
    private static final By ERROR_MESSAGE = By.cssSelector("pre#error.form-error-password-email");

    //соединяем и ищем элементы по каждому требованию от пункта 3 по 5
    @Test
    void task2() {
        driver.findElement(EMAIL_FIELD).sendKeys(data_task1().emailField);
        driver.findElement(PASSWORD_FIELD).sendKeys(data_task1().passwordField);
        driver.findElement(SUBMIT_BUTTON).click();

        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE));

        String actualMessage = errorMessage.getText();
        String expectedMessage = "Некорректный email или пароль";
        assertEquals(expectedMessage, actualMessage, "Текст ошибки не совпадает");
        assertTrue(errorMessage.isDisplayed(), "Сообщение об ошибке должно отображаться");
    }
}