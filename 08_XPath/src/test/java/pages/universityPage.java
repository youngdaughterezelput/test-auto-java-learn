package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class universityPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL = "https://qa.skillbox.ru/module16/maincatalog/";

    public universityPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(URL);
        takeScreenshot("after_open.png");

        WebElement coursesContainer = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[@id='__layout']/div/main/div/div[3]")
                )
        );
        takeScreenshot("before_scroll.png");

        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'start'});", coursesContainer
        );

        wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[@id='__layout']/div/main/div/div[3]/div")
                )
        );
        takeScreenshot("after_scroll.png");
    }

    public boolean isElementVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.isDisplayed();
        } catch (Exception e) {
            takeScreenshot("visibility_failed.png");
            return false;
        }
    }

    public int countElements(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        return driver.findElements(locator).size();
    }

    public void takeScreenshot(String fileName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        File destFile = new File("screenshots/" + fileName);
        try {
            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            System.err.println("Не удалось сохранить скриншот: " + fileName);
            e.printStackTrace();
        }
    }
}