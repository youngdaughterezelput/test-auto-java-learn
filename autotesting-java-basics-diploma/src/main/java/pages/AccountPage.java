package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {
    private static final String DEFAULT_ACCOUNT_URL = "https://intershop5.skillbox.ru/my-account/";

    private final By pageTitle = By.cssSelector(".page_header_wrap h2.entry-title");
    private final By loginForm = By.cssSelector("form.woocommerce-form-login");
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By rememberMeCheckbox = By.id("rememberme");
    private final By loginButton = By.cssSelector("button[name='login']");
    private final By lostPasswordLink = By.cssSelector(".lost_password a");
    private final By accountNavigation = By.cssSelector("nav.woocommerce-MyAccount-navigation");
    private final By accountContent = By.cssSelector(".woocommerce-MyAccount-content");
    private final By logoutLink = By.cssSelector("a[href*='customer-logout']");
    private final By errorMessage = By.cssSelector("ul.woocommerce-error");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public AccountPage open() {
        driver.get(System.getProperty("account.url", DEFAULT_ACCOUNT_URL));
        return this;
    }

    public AccountPage waitUntilLoginFormLoaded() {
        waitUntilPageReady();
        waitUntilVisible(pageTitle);
        waitUntilVisible(loginForm);
        return this;
    }

    public AccountPage waitUntilLoggedIn() {
        waitUntilPageReady();
        waitUntilVisible(pageTitle);
        waitUntilVisible(accountNavigation);
        waitUntilVisible(accountContent);
        return this;
    }

    public String getPageTitle() {
        return getTextContent(driver.findElement(pageTitle));
    }

    public boolean isLoginFormVisible() {
        return driver.findElement(loginForm).isDisplayed();
    }

    public boolean areLoginControlsVisible() {
        return driver.findElement(usernameInput).isDisplayed()
            && driver.findElement(passwordInput).isDisplayed()
            && driver.findElement(rememberMeCheckbox).isDisplayed()
            && driver.findElement(loginButton).isDisplayed();
    }

    public boolean isLostPasswordLinkVisible() {
        return driver.findElement(lostPasswordLink).isDisplayed();
    }

    public AccountPage login(String username, String password) {
        fillLoginForm(username, password);
        waitUntilClickable(loginButton).click();
        return waitUntilLoggedIn();
    }

    public AccountPage loginExpectingError(String username, String password) {
        fillLoginForm(username, password);
        waitUntilClickable(loginButton).click();
        waitUntilVisible(errorMessage);
        return this;
    }

    public AccountPage submitEmptyLoginForm() {
        waitUntilClickable(loginButton).click();
        waitUntilVisible(errorMessage);
        return this;
    }

    public boolean isLoggedIn() {
        return !driver.findElements(accountNavigation).isEmpty()
            && driver.findElement(accountNavigation).isDisplayed();
    }

    public String getAccountContent() {
        return getTextContent(driver.findElement(accountContent));
    }

    public String getErrorMessage() {
        return getTextContent(driver.findElement(errorMessage));
    }

    public AccountPage logout() {
        waitUntilClickable(logoutLink).click();
        return waitUntilLoginFormLoaded();
    }

    private void fillLoginForm(String username, String password) {
        clearAndType(usernameInput, username);
        clearAndType(passwordInput, password);
    }
}
