package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static locators.bookShopLocators.*;

public class bookShopPage {
    private static WebDriverWait wait;
    public static WebDriver driver;

    public bookShopPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private static final String url_main = "https://qajava.skillbox.ru/index.html";
    ///private static final String url_checkout = "https://qajava.skillbox.ru/checkout.html";

    public void open() {
        driver.get(url_main);
    }

    public void clickAboutShop() {
        var element = wait.until(ExpectedConditions.visibilityOfElementLocated(titleBestBook));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public boolean isBestsellersVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titleBestBook)).isDisplayed();
    }

    public boolean search(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchFields)).isDisplayed();
    }
}
