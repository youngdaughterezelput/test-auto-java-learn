package tests.checkout_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CheckoutPage;

public class CheckoutOrderTest extends CheckoutTestBase {
    @Test
    @DisplayName("Заказ с корректными данными успешно оформляется")
    void shouldPlaceOrderWithValidBillingDetails() {
        CheckoutPage checkoutPage = openCheckoutWithProduct()
            .fillBillingDetails(validCheckoutDetails())
            .placeOrder();

        assertAll(
            () -> assertTrue(checkoutPage.isOrderConfirmed(),
                "После оформления должна отображаться информация о заказе"),
            () -> assertFalse(checkoutPage.getConfirmationMessage().isBlank(),
                "Должно отображаться подтверждение оформления"),
            () -> assertFalse(checkoutPage.getOrderNumber().isBlank(),
                "Оформленному заказу должен быть присвоен номер")
        );
    }
}
