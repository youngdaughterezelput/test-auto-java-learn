package tests.checkout_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CheckoutPage;

public class CheckoutCouponTest extends CheckoutTestBase {
    private static final String COUPON_CODE = "sert500";
    private static final BigDecimal COUPON_DISCOUNT = new BigDecimal("500.00");

    @Test
    @DisplayName("Купон sert500 на checkout уменьшает итоговую сумму на 500 рублей")
    void shouldApplyCouponAndReduceOrderTotal() {
        CheckoutPage checkoutPage = openCheckoutWithProduct();
        BigDecimal totalBeforeCoupon = checkoutPage.getOrderTotal();
        checkoutPage.applyCoupon(COUPON_CODE);

        assertAll(
            () -> assertTrue(checkoutPage.isCouponApplied(COUPON_CODE),
                "Применённый купон должен отображаться в заказе"),
            () -> assertEquals(0, COUPON_DISCOUNT.compareTo(checkoutPage.getCouponDiscount()),
                "Скидка по купону должна составлять 500 рублей"),
            () -> assertEquals(0,
                totalBeforeCoupon.subtract(COUPON_DISCOUNT).compareTo(checkoutPage.getOrderTotal()),
                "Итоговая сумма должна уменьшиться на размер скидки")
        );
    }
}
