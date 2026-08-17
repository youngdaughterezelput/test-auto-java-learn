package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {
    private static final String DEFAULT_REGISTRATION_URL = "https://intershop5.skillbox.ru/register/";

    private final By pageTitle = By.cssSelector(".page_header_wrap h2.entry-title");
    private final By registrationForm = By.cssSelector("form.woocommerce-form-register");
    private final By usernameInput = By.id("reg_username");
    private final By emailInput = By.id("reg_email");
    private final By passwordInput = By.id("reg_password");
    private final By registerButton = By.cssSelector("button[name='register']");
    private final By errorMessage = By.cssSelector("ul.woocommerce-error");
    private final By successMessage = By.xpath(
        "//div[contains(@class,'content-page')]//div[normalize-space()='Регистрация завершена']"
    );
    private final By logoutLink = By.cssSelector(".login-woocommerce a.logout");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public RegistrationPage open() {
        driver.get(System.getProperty("registration.url", DEFAULT_REGISTRATION_URL));
        return this;
    }

    public RegistrationPage waitUntilLoaded() {
        waitUntilPageReady();
        waitUntilVisible(pageTitle);
        waitUntilVisible(registrationForm);
        return this;
    }

    public String getPageTitle() {
        return getTextContent(driver.findElement(pageTitle));
    }

    public boolean areRegistrationControlsVisible() {
        return driver.findElement(usernameInput).isDisplayed()
            && driver.findElement(emailInput).isDisplayed()
            && driver.findElement(passwordInput).isDisplayed()
            && driver.findElement(registerButton).isDisplayed();
    }

    public RegistrationPage register(String username, String email, String password) {
        fillRegistrationForm(username, email, password);
        waitUntilClickable(registerButton).click();
        waitUntilVisible(successMessage);
        waitUntilVisible(logoutLink);
        return this;
    }

    public RegistrationPage registerExpectingError(String username, String email, String password) {
        fillRegistrationForm(username, email, password);
        waitUntilClickable(registerButton).click();
        waitUntilVisible(errorMessage);
        return this;
    }

    public RegistrationPage submitInvalidEmail(String username, String email, String password) {
        fillRegistrationForm(username, email, password);
        waitUntilClickable(registerButton).click();
        return this;
    }

    public String getEmailValidationMessage() {
        return driver.findElement(emailInput).getDomProperty("validationMessage");
    }

    public String getErrorMessage() {
        return getTextContent(driver.findElement(errorMessage));
    }

    public boolean isRegistrationFormVisible() {
        return driver.findElement(registrationForm).isDisplayed();
    }

    public boolean isRegistrationCompleted() {
        return driver.findElement(successMessage).isDisplayed();
    }

    public boolean isUserAuthenticated() {
        return driver.findElement(logoutLink).isDisplayed();
    }

    public AccountPage openAccount() {
        return new AccountPage(driver).open().waitUntilLoggedIn();
    }

    private void fillRegistrationForm(String username, String email, String password) {
        clearAndType(usernameInput, username);
        clearAndType(emailInput, email);
        clearAndType(passwordInput, password);
    }
}
