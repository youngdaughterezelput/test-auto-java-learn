package pages;

import locators.cartLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static locators.cartLocators.cancelButton;

public class cartBookShop {
    private static WebDriverWait wait;
    public static WebDriver driver;

    public cartBookShop(WebDriver driver) {
        cartBookShop.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private static final String url_main = "https://qajava.skillbox.ru/index.html";
    private static final String url_search = "https://qajava.skillbox.ru/search.html";

    public static void open() {
        driver.get(url_main);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        wait.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
    }

    public static void open_search() {
        driver.get(url_search);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
    }

    public boolean isBookAddedToOrders() {
        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                cartLocators.addedBook)).isDisplayed();
    }

    public void scrollTo(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }
    public void scrollToNewBooks() {
        scrollTo(cartLocators.newBooksTitle);
    }

    public void clickSecondBookOrderTwice() {

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        cartLocators.secondBookOrderBtn));

        // первый клик
        btn.click();

        // небольшой wait чтобы DOM обновился
        wait.until(ExpectedConditions.elementToBeClickable(btn));

        // второй клик
        btn.click();
    }

    public boolean isCheckoutOpened() {
        return wait.until(
                ExpectedConditions.urlContains("checkout.html"));
    }

    public boolean isOrderHeaderVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartLocators.orderHeader)).isDisplayed();
    }

    public String getTotalPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartLocators.totalPrice)).getText();
    }

    public boolean clickCancel() {
        return wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).isDisplayed();
    }
}
