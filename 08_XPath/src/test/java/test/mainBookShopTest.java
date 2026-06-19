package test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.bookShopPage;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static locators.bookShopLocators.titleBestBook;
import static pages.bookShopPage.driver;

public class mainBookShopTest {
    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Проверить заголовок 'Бестеллеры'")
    public void bestsellersTitleIsVisibleTest() {
        bookShopPage page = new bookShopPage(driver);
        page.open();
        assertTrue(page.isBestsellersVisible(null), "Заголовок 'Бестселлеры' не виден");
    }

    @Test
    @DisplayName("Прокрутка до заголовка 'Бестселлеры'")
    public void scrollToBestsellersTest() {
        bookShopPage page = new bookShopPage(driver);
        page.open();
        page.clickAboutShop();
        // Проверяем, что элемент виден после прокрутки
        assertTrue((driver.findElement(titleBestBook)).isDisplayed(), "Заголовок 'Бестселлеры' не виден после прокрутки");
    }

    @Test
    @DisplayName("Поиск строки поиска")
    public void logoVisibleTest() {
        bookShopPage page = new bookShopPage(driver);
        page.open();
        assertTrue(page.search(null), "Строка поиска не отображается");
    }

}
