package test;

import org.junit.jupiter.api.*;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.cartBookShop;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pages.cartBookShop.driver;

public class cartTest {
    @BeforeAll
    public static void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Test
    @DisplayName("Оформление второй книги из новинок")
    public void orderSecondBookTest() {

        cartBookShop page = new cartBookShop(driver);
        cartBookShop.open();
        page.scrollToNewBooks();
        page.clickSecondBookOrderTwice();

        assertTrue(page.isCheckoutOpened(),"Не произошел переход на checkout");
        assertTrue(page.isBookAddedToOrders(),"Книга не появилась в заказах");
        // проверка заголовка
        assertTrue(page.isOrderHeaderVisible(),"Заголовок 'Ваш заказ' не отображается");
        // динамическая проверка суммы
        String total = page.getTotalPrice();
        assertFalse(total.isEmpty(), "Итоговая сумма пустая");
        assertTrue(total.matches(".*\\d+.*"),
                "Сумма не содержит число");
        System.out.println("Итоговая сумма: " + total);
    }

    @Test
    @DisplayName("Проверить на странице поиска кнопку 'Отменить'")
    public void cancelBtnSearchPageTest() {
        cartBookShop page = new cartBookShop(driver);
        cartBookShop.open_search();
        assertTrue(page.clickCancel(),"Кнопку отменить не видно на странице");
    }
}
