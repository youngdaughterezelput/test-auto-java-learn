import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By submitButton = By.cssSelector("body > main > section:nth-child(2) > div > form > p:nth-child(4) > button");
    private By resultText = By.className("form-result");
    private By errorTitle = By.className("form-error");

    public RegisterPage open() {
        driver.get("https://lm.skillbox.cc/qa_tester/module06/register/");
        return this;
    }

    public RegisterPage fillName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        return this;
    }

    public RegisterPage fillEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        return this;
    }

    public RegisterPage fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        return this;
    }

    public RegisterPage submit() {
        driver.findElement(submitButton).click();
        return this;
    }

    public String getResultText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultText))
                .getText()
                .trim();
    }

    public String getErrorTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorTitle))
                .getText()
                .trim();
    }
}
