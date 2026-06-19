import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CinemaPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CinemaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public CinemaPage open() {
        driver.get("https://lm.skillbox.cc/qa_tester/module05/practice1/");
        return this;
    }

    private By getEmailField = By.id("email");
    private By getPasswordField = By.id("password");
    private By getSubmitPasswordField = By.id("confirm_password");

    public boolean fillEmail() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(getEmailField)).isDisplayed();
    }

    public boolean fillPassword() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(getPasswordField)).isDisplayed();
    }

    public boolean fillSubmitPassword() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(getSubmitPasswordField)).isDisplayed();
    }
}
