package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    private final By productTitle = By.cssSelector("h1.product_title");
    private final By productSummary = By.cssSelector("div.summary");
    private final String expectedProductName;

    public ProductPage(WebDriver driver, String expectedProductName) {
        super(driver);
        this.expectedProductName = expectedProductName;
    }

    public ProductPage waitUntilLoaded() {
        waitUntilPageReady();
        waitUntilVisible(productTitle);
        waitUntilVisible(productSummary);
        return this;
    }

    public String getProductTitle() {
        return getTextContent(driver.findElement(productTitle));
    }

    public String getExpectedProductName() {
        return expectedProductName;
    }
}
