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

public class task2 {
    private static WebDriver driver;
    private static WebDriverWait wait;

    private static data_task1 data_task1() {
        return new data_task1(
                "@",
                "123"
        );
    }

    @BeforeAll
    public static void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        new pageAuth(driver).open();
    }

    @AfterAll
    public static void tearDown() {
        driver.quit();
    }

    private static final By EMAIL_FIELD = By.cssSelector("#email");
    private static final By PASSWORD_FIELD = By.cssSelector("#password");
    private static final By SUBMIT_BUTTON = By.cssSelector("#login-form > p:nth-child(4)");
    private static final By ERROR_MESSAGE = By.cssSelector("#error");

    @Test
    public void task2(){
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
