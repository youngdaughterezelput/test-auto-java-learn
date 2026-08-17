package pages;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement waitUntilVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitUntilClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void clickWhenReady(By locator) {
        wait.until(driver -> {
            try {
                WebElement element = ExpectedConditions.elementToBeClickable(locator).apply(driver);
                if (element == null) {
                    return false;
                }
                element.click();
                return true;
            } catch (StaleElementReferenceException | ElementClickInterceptedException exception) {
                return false;
            }
        });
    }

    protected List<WebElement> waitUntilAllPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    protected void waitUntilPageReady() {
        wait.until(driver -> "complete".equals(
            ((JavascriptExecutor) driver).executeScript("return document.readyState")
        ));
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});",
            element
        );
    }

    protected String getTextContent(WebElement element) {
        return element.getDomProperty("textContent").trim();
    }

    protected List<String> getTextContents(By locator) {
        return wait.until(driver -> {
            try {
                List<WebElement> elements = driver.findElements(locator);
                if (elements.isEmpty()) {
                    return null;
                }
                return elements.stream().map(this::getTextContent).toList();
            } catch (StaleElementReferenceException exception) {
                return null;
            }
        });
    }

    protected void clearAndType(By locator, String value) {
        WebElement field = waitUntilVisible(locator);
        field.clear();
        field.sendKeys(value);
    }

    protected BigDecimal parseMoney(WebElement element) {
        String normalized = getTextContent(element)
            .replace('−', '-')
            .replaceAll("[^0-9,.-]", "")
            .replace(',', '.');
        return new BigDecimal(normalized);
    }

    protected BigDecimal getMoney(By locator) {
        return wait.until(driver -> {
            try {
                return parseMoney(driver.findElement(locator));
            } catch (StaleElementReferenceException exception) {
                return null;
            }
        });
    }

    protected long getVerticalScrollOffset() {
        Object scrollOffset = ((JavascriptExecutor) driver).executeScript("return window.pageYOffset;");
        return scrollOffset instanceof Number ? ((Number) scrollOffset).longValue() : -1L;
    }
}
