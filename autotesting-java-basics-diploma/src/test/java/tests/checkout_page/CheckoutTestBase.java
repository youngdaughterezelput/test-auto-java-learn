package tests.checkout_page;

import pages.CatalogPage;
import pages.CheckoutDetails;
import pages.CheckoutPage;
import pages.RegistrationPage;
import tests.BaseTest;
import tests.TestUser;

abstract class CheckoutTestBase extends BaseTest {
    private TestUser currentUser;

    protected CheckoutPage openCheckoutWithProduct() {
        currentUser = TestUser.unique();
        new RegistrationPage(driver)
            .open()
            .waitUntilLoaded()
            .register(currentUser.username(), currentUser.email(), currentUser.password());

        return new CatalogPage(driver)
            .open()
            .waitUntilLoaded()
            .addAvailableProductToCart()
            .proceedToCheckout()
            .waitUntilCheckoutFormLoaded();
    }

    protected CheckoutDetails validCheckoutDetails() {
        if (currentUser == null) {
            throw new IllegalStateException("Сначала необходимо открыть checkout с товаром");
        }
        return new CheckoutDetails(
            "Иван",
            "Тестов",
            "ул. Тестовая, д. 1",
            "Москва",
            "Москва",
            "101000",
            "+79991234567",
            currentUser.email()
        );
    }

    protected String currentUserEmail() {
        if (currentUser == null) {
            throw new IllegalStateException("Сначала необходимо открыть checkout с товаром");
        }
        return currentUser.email();
    }
}
