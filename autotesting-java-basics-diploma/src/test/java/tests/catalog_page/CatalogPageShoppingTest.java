package tests.catalog_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.CatalogPage;
import tests.BaseTest;

public class CatalogPageShoppingTest extends BaseTest {
    @Test
    @DisplayName("Доступный товар каталога добавляется в корзину")
    void shouldAddAvailableProductToCart() {
        CartPage cartPage = new CatalogPage(driver)
            .open()
            .waitUntilLoaded()
            .addAvailableProductToCart();

        assertAll(
            () -> assertEquals("Корзина", cartPage.getPageTitle()),
            () -> assertTrue(cartPage.getProductNames().contains(cartPage.getAddedProductName()),
                "Корзина должна содержать выбранный товар")
        );
    }
}
