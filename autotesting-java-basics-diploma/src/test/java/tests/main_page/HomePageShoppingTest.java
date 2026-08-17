package tests.main_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.HomePage;
import tests.BaseTest;

public class HomePageShoppingTest extends BaseTest {
    @Test
    @DisplayName("Доступный товар из распродажи добавляется в корзину")
    void shouldAddAvailableSaleProductToCart() {
        CartPage cartPage = new HomePage(driver)
            .open()
            .waitUntilLoaded()
            .addAvailableSaleProductToCart();
        assertAll(
            () -> assertEquals("Корзина", cartPage.getPageTitle()),
            () -> assertTrue(cartPage.getProductNames().contains(cartPage.getAddedProductName()),
                "В корзине должен отображаться добавленный товар")
        );
    }
}
