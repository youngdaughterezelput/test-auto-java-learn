package pages;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultsPage extends BasePage {
    private final By pageTitle = By.cssSelector("#title_bread_wrap h1.entry-title");
    private final By productTitles = By.cssSelector("ul.products li.product h3");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public SearchResultsPage waitUntilLoaded() {
        waitUntilPageReady();
        waitUntilVisible(pageTitle);
        waitUntilAllPresent(productTitles);
        return this;
    }

    public String getPageTitle() {
        return getTextContent(driver.findElement(pageTitle));
    }

    public List<String> getProductTitles() {
        return driver.findElements(productTitles).stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }
}
