package tests.cart_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.CatalogPage;
import tests.BaseTest;

public class CartEmptyStateTest extends BaseTest {
    @Test
    @DisplayName("Пустая корзина сообщает об отсутствии товаров и позволяет вернуться в магазин")
    void shouldDisplayEmptyStateAndReturnToShop() {
        CartPage cartPage = new CartPage(driver)
            .open()
            .waitUntilLoaded();
        assertAll(
            () -> assertEquals("Корзина", cartPage.getPageTitle()),
            () -> assertTrue(cartPage.isEmpty(), "Корзина должна быть пустой"),
            () -> assertEquals("Корзина пуста.", cartPage.getEmptyCartMessage()),
            () -> assertTrue(cartPage.isReturnToShopButtonVisible(),
                "Кнопка возврата в магазин должна отображаться")
        );
        CatalogPage shopPage = cartPage.returnToShop();
        assertEquals("Все товары", shopPage.getPageTitle(),
            "Кнопка должна открывать страницу всех товаров");
    }
}
