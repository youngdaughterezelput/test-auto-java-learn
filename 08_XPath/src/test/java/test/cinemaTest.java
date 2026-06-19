package test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import locators.cinemaLocators;
import pages.homeCinemaPage;

import java.util.List;

public class cinemaTest {
    WebDriver driver;
    homeCinemaPage cinemaPage;

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        cinemaPage = new homeCinemaPage(driver);
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    @DisplayName("Найти локаторы для сайта домашнего кинотеатра")
    void checkXpathLocators() {

        cinemaPage.open();
        try{
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.prevSliderBtn), "Prev btn not found");
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.learnMoreSlider));
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.inactiveFilters));
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.buttonsAll));
            cinemaPage.scrollToAndCheckElement(cinemaLocators.subscribeNowBtn);
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.subscribeNowBtn), "Subscribe btn not found");
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.clientImages), "Client images not found");
            cinemaPage.scrollToAndCheckElement(cinemaLocators.pricesAfterAmateur);
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.pricesAfterAmateur), "Prices after not found");
            List<WebElement> inputs = driver.findElements(cinemaLocators.formInputsBeforeMsg);
            System.out.println("Найдено полей ввода перед 'Текст сообщения': " + inputs.size());
            assertTrue(cinemaPage.isElementPresent(cinemaLocators.formInputsBeforeMsg), "Form inputs not found");
        } catch (Exception e) {
            cinemaPage.takeScreenshot("notFoundElement.png");
            throw e;
        }
    }
}
