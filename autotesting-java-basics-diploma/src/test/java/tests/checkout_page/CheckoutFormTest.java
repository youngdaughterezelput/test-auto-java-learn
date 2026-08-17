package tests.checkout_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CheckoutPage;

public class CheckoutFormTest extends CheckoutTestBase {
    @Test
    @DisplayName("Checkout отображает данные покупателя, состав заказа и способы оплаты")
    void shouldDisplayCheckoutFormAndOrderSummary() {
        CheckoutPage checkoutPage = openCheckoutWithProduct();
        assertAll(
            () -> assertEquals("Оформление заказа", checkoutPage.getPageTitle()),
            () -> assertTrue(checkoutPage.areBillingFieldsVisible(),
                "Обязательные поля покупателя должны отображаться"),
            () -> assertEquals(currentUserEmail(), checkoutPage.getBillingEmail(),
                "Email авторизованного пользователя должен подставляться в форму"),
            () -> assertTrue(checkoutPage.isOrderReviewVisible(),
                "Состав заказа должен отображаться"),
            () -> assertTrue(checkoutPage.getOrderProductNames().stream()
                    .anyMatch(name -> name.contains(checkoutPage.getExpectedProductName())),
                "Checkout должен содержать добавленный товар"),
            () -> assertEquals(0,
                checkoutPage.getExpectedTotal().compareTo(checkoutPage.getOrderTotal()),
                "Итог checkout должен совпадать с итогом корзины"),
            () -> assertFalse(checkoutPage.getPaymentMethodNames().isEmpty(),
                "Должен быть доступен хотя бы один способ оплаты"),
            () -> assertTrue(checkoutPage.isPlaceOrderButtonVisible(),
                "Кнопка оформления заказа должна отображаться")
        );
    }

    @Test
    @DisplayName("Отправка checkout без обязательных данных показывает ошибки")
    void shouldRejectOrderWithoutRequiredBillingDetails() {
        CheckoutPage checkoutPage = openCheckoutWithProduct()
            .submitEmptyOrder();
        List<String> errors = checkoutPage.getValidationErrors();
        String allErrors = String.join(" ", errors);
        assertAll(
            () -> assertFalse(errors.isEmpty(),
                "Должны отображаться ошибки заполнения формы"),
            () -> assertTrue(allErrors.contains("Имя"),
                "Ошибка должна указывать на обязательное имя"),
            () -> assertTrue(allErrors.contains("Телефон"),
                "Ошибка должна указывать на обязательный телефон"),
            () -> assertFalse(checkoutPage.isOrderConfirmed(),
                "Заказ с незаполненными обязательными полями не должен создаваться")
        );
    }

    @Test
    @DisplayName("Checkout отклоняет заказ с некорректным email")
    void shouldRejectOrderWithInvalidEmail() {
        CheckoutPage checkoutPage = openCheckoutWithProduct()
            .submitWithInvalidEmail(validCheckoutDetails(), "invalid-email");
        String feedback = checkoutPage.getEmailValidationFeedback().toLowerCase();

        assertAll(
            () -> assertTrue(feedback.contains("почт") || feedback.contains("email"),
                "Сообщение должно указывать на некорректный email"),
            () -> assertFalse(checkoutPage.isOrderConfirmed(),
                "Заказ с некорректным email не должен создаваться")
        );
    }

    @Test
    @DisplayName("Пользователь может выбрать оплату при доставке")
    void shouldSelectCashOnDelivery() {
        CheckoutPage checkoutPage = openCheckoutWithProduct()
            .selectCashOnDelivery();

        assertAll(
            () -> assertTrue(checkoutPage.isCashOnDeliverySelected(),
                "Способ оплаты при доставке должен быть выбран"),
            () -> assertTrue(checkoutPage.isCashOnDeliveryDescriptionVisible(),
                "Описание выбранного способа оплаты должно отображаться")
        );
    }
}
