package tests.cart_page;

import pages.CartPage;
import pages.CatalogPage;
import tests.BaseTest;

abstract class CartTestBase extends BaseTest {
    protected CartPage openCartWithProduct() {
        return new CatalogPage(driver)
            .open()
            .waitUntilLoaded()
            .addAvailableProductToCart();
    }
}
