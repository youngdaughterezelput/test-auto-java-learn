package tests.cart_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.CheckoutPage;

public class CartWithProductTest extends CartTestBase {
    private static final String COUPON_CODE = "sert500";
    private static final BigDecimal COUPON_DISCOUNT = new BigDecimal("500.00");

    @Test
    @DisplayName("Корзина отображает выбранный товар и корректные итоговые суммы")
    void shouldDisplayProductAndCorrectTotals() {
        CartPage cartPage = openCartWithProduct();
        BigDecimal productPrice = cartPage.getFirstProductPrice();
        assertAll(
            () -> assertEquals("Корзина", cartPage.getPageTitle()),
            () -> assertEquals(1, cartPage.getProductsCount()),
            () -> assertTrue(cartPage.getProductNames().contains(cartPage.getAddedProductName()),
                "Корзина должна содержать добавленный товар"),
            () -> assertEquals(1, cartPage.getFirstProductQuantity(),
                "Исходное количество товара должно быть равно одному"),
            () -> assertTrue(productPrice.compareTo(BigDecimal.ZERO) > 0,
                "Цена товара должна быть положительной"),
            () -> assertEquals(0, productPrice.compareTo(cartPage.getFirstProductSubtotal()),
                "Стоимость одной позиции должна совпадать с её ценой"),
            () -> assertEquals(0, productPrice.compareTo(cartPage.getOrderTotal()),
                "Итог одного товара должен совпадать с его ценой"),
            () -> assertTrue(cartPage.isCouponFormVisible(), "Форма купона должна отображаться"),
            () -> assertTrue(cartPage.isCheckoutButtonVisible(),
                "Кнопка оформления заказа должна отображаться")
        );
    }

    @Test
    @DisplayName("Купон sert500 уменьшает итог на 500 рублей и сохраняет акционную цену товара")
    void shouldApplyCouponAndKeepSalePrice() {
        CartPage cartPage = openCartWithProduct();
        BigDecimal salePriceBeforeCoupon = cartPage.getFirstProductPrice();
        BigDecimal totalBeforeCoupon = cartPage.getOrderTotal();
        cartPage.applyCoupon(COUPON_CODE);
        assertAll(
            () -> assertTrue(cartPage.isCouponApplied(COUPON_CODE),
                "Применённый купон должен отображаться в итогах"),
            () -> assertEquals(0, COUPON_DISCOUNT.compareTo(cartPage.getCouponDiscount()),
                "Скидка по купону должна составлять 500 рублей"),
            () -> assertEquals(0, salePriceBeforeCoupon.compareTo(cartPage.getFirstProductPrice()),
                "Акционная цена товара не должна меняться после применения купона"),
            () -> assertEquals(0,
                totalBeforeCoupon.subtract(COUPON_DISCOUNT).compareTo(cartPage.getOrderTotal()),
                "Итоговая сумма должна уменьшиться на размер скидки")
        );
    }

    @Test
    @DisplayName("Удаление единственного товара переводит корзину в пустое состояние")
    void shouldRemoveProductAndDisplayEmptyState() {
        CartPage cartPage = openCartWithProduct()
            .removeFirstProduct();
        assertAll(
            () -> assertTrue(cartPage.isEmpty(), "После удаления корзина должна стать пустой"),
            () -> assertEquals("Корзина пуста.", cartPage.getEmptyCartMessage()),
            () -> assertEquals(0, cartPage.getProductsCount())
        );
    }

    @Test
    @DisplayName("Кнопка оформления заказа открывает страницу оформления")
    void shouldProceedToCheckout() {
        CheckoutPage checkoutPage = openCartWithProduct()
            .proceedToCheckout();
        assertAll(
            () -> assertEquals("Оформление заказа", checkoutPage.getPageTitle()),
            () -> assertTrue(checkoutPage.isAuthorizationRequired(),
                "Для гостя должно отображаться требование авторизации")
        );
    }
}
