package pages;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private final By pageTitle = By.cssSelector(".page_header_wrap h2.entry-title");
    private final By checkoutContent = By.cssSelector("article .woocommerce");
    private final By checkoutForm = By.cssSelector("form.checkout");
    private final By firstNameInput = By.id("billing_first_name");
    private final By lastNameInput = By.id("billing_last_name");
    private final By countrySelect = By.id("billing_country");
    private final By addressInput = By.id("billing_address_1");
    private final By cityInput = By.id("billing_city");
    private final By stateInput = By.id("billing_state");
    private final By postcodeInput = By.id("billing_postcode");
    private final By phoneInput = By.id("billing_phone");
    private final By emailInput = By.id("billing_email");
    private final By orderReview = By.id("order_review");
    private final By orderProductNames = By.cssSelector("#order_review tr.cart_item .product-name");
    private final By orderTotal = By.cssSelector("#order_review tr.order-total .amount");
    private final By paymentMethodLabels = By.cssSelector("#payment .wc_payment_method > label");
    private final By cashOnDeliveryInput = By.id("payment_method_cod");
    private final By cashOnDeliveryLabel = By.cssSelector("label[for='payment_method_cod']");
    private final By cashOnDeliveryDescription = By.cssSelector(".payment_box.payment_method_cod");
    private final By couponToggle = By.cssSelector(".woocommerce-form-coupon-toggle a.showcoupon");
    private final By couponForm = By.cssSelector("form.checkout_coupon");
    private final By couponInput = By.cssSelector("form.checkout_coupon input[name='coupon_code']");
    private final By applyCouponButton = By.cssSelector("form.checkout_coupon button[name='apply_coupon']");
    private final By appliedCoupon = By.cssSelector("#order_review tr.cart-discount");
    private final By couponDiscount = By.cssSelector("#order_review tr.cart-discount .amount");
    private final By placeOrderButton = By.id("place_order");
    private final By checkoutErrors = By.cssSelector("ul.woocommerce-error li");
    private final By orderConfirmation = By.cssSelector(".woocommerce-order");
    private final By confirmationMessage = By.cssSelector(".woocommerce-thankyou-order-received");
    private final By orderNumber = By.cssSelector(".woocommerce-order-overview__order strong");
    private final String expectedProductName;
    private final BigDecimal expectedTotal;

    public CheckoutPage(WebDriver driver) {
        this(driver, null, null);
    }

    public CheckoutPage(WebDriver driver, String expectedProductName, BigDecimal expectedTotal) {
        super(driver);
        this.expectedProductName = expectedProductName;
        this.expectedTotal = expectedTotal;
    }

    public CheckoutPage waitUntilLoaded() {
        waitUntilPageReady();
        waitUntilVisible(pageTitle);
        waitUntilVisible(checkoutContent);
        wait.until(driver -> !driver.findElements(checkoutForm).isEmpty()
            || getTextContent(driver.findElement(checkoutContent))
                .contains("Для оформления заказа необходимо авторизоваться"));
        return this;
    }

    public CheckoutPage waitUntilCheckoutFormLoaded() {
        waitUntilLoaded();
        waitUntilVisible(checkoutForm);
        waitUntilVisible(orderReview);
        waitUntilVisible(placeOrderButton);
        return this;
    }

    public String getPageTitle() {
        return getTextContent(driver.findElement(pageTitle));
    }

    public boolean isAuthorizationRequired() {
        return getTextContent(driver.findElement(checkoutContent))
            .contains("Для оформления заказа необходимо авторизоваться");
    }

    public boolean areBillingFieldsVisible() {
        return driver.findElement(firstNameInput).isDisplayed()
            && driver.findElement(lastNameInput).isDisplayed()
            && driver.findElement(countrySelect).isDisplayed()
            && driver.findElement(addressInput).isDisplayed()
            && driver.findElement(cityInput).isDisplayed()
            && driver.findElement(stateInput).isDisplayed()
            && driver.findElement(postcodeInput).isDisplayed()
            && driver.findElement(phoneInput).isDisplayed()
            && driver.findElement(emailInput).isDisplayed();
    }

    public boolean isOrderReviewVisible() {
        return driver.findElement(orderReview).isDisplayed();
    }

    public boolean isPlaceOrderButtonVisible() {
        return driver.findElement(placeOrderButton).isDisplayed();
    }

    public List<String> getOrderProductNames() {
        return getTextContents(orderProductNames);
    }

    public BigDecimal getOrderTotal() {
        return getMoney(orderTotal);
    }

    public List<String> getPaymentMethodNames() {
        return getTextContents(paymentMethodLabels);
    }

    public String getBillingEmail() {
        return driver.findElement(emailInput).getDomProperty("value");
    }

    public String getExpectedProductName() {
        return expectedProductName;
    }

    public BigDecimal getExpectedTotal() {
        return expectedTotal;
    }

    public CheckoutPage submitEmptyOrder() {
        clickWhenReady(placeOrderButton);
        waitUntilAllPresent(checkoutErrors);
        return this;
    }

    public List<String> getValidationErrors() {
        return getTextContents(checkoutErrors);
    }

    public CheckoutPage fillBillingDetails(CheckoutDetails details) {
        clearAndType(firstNameInput, details.firstName());
        clearAndType(lastNameInput, details.lastName());
        clearAndType(addressInput, details.address());
        clearAndType(cityInput, details.city());
        clearAndType(stateInput, details.state());
        clearAndType(postcodeInput, details.postcode());
        clearAndType(phoneInput, details.phone());
        clearAndType(emailInput, details.email());
        return this;
    }

    public CheckoutPage submitWithInvalidEmail(CheckoutDetails details, String invalidEmail) {
        fillBillingDetails(details);
        clearAndType(emailInput, invalidEmail);
        clickWhenReady(placeOrderButton);
        wait.until(driver -> !getEmailBrowserValidationMessage().isBlank()
            || !driver.findElements(checkoutErrors).isEmpty());
        return this;
    }

    public String getEmailValidationFeedback() {
        String browserMessage = getEmailBrowserValidationMessage();
        if (!browserMessage.isBlank()) {
            return browserMessage;
        }
        return String.join(" ", getValidationErrors());
    }

    public CheckoutPage selectCashOnDelivery() {
        clickWhenReady(cashOnDeliveryLabel);
        wait.until(driver -> Boolean.parseBoolean(
            driver.findElement(cashOnDeliveryInput).getDomProperty("checked")
        ));
        waitUntilVisible(cashOnDeliveryDescription);
        return this;
    }

    public boolean isCashOnDeliverySelected() {
        return Boolean.parseBoolean(driver.findElement(cashOnDeliveryInput).getDomProperty("checked"));
    }

    public boolean isCashOnDeliveryDescriptionVisible() {
        return driver.findElement(cashOnDeliveryDescription).isDisplayed();
    }

    public CheckoutPage applyCoupon(String couponCode) {
        clickWhenReady(couponToggle);
        waitUntilVisible(couponForm);
        clearAndType(couponInput, couponCode);
        clickWhenReady(applyCouponButton);
        waitUntilVisible(appliedCoupon);
        return this;
    }

    public boolean isCouponApplied(String couponCode) {
        return getTextContent(driver.findElement(appliedCoupon))
            .toLowerCase(Locale.ROOT)
            .contains(couponCode.toLowerCase(Locale.ROOT));
    }

    public BigDecimal getCouponDiscount() {
        return getMoney(couponDiscount).abs();
    }

    public CheckoutPage placeOrder() {
        clickWhenReady(placeOrderButton);
        waitUntilVisible(orderConfirmation);
        waitUntilVisible(confirmationMessage);
        return this;
    }

    public String getConfirmationMessage() {
        return getTextContent(driver.findElement(confirmationMessage));
    }

    public String getOrderNumber() {
        return getTextContent(driver.findElement(orderNumber));
    }

    public boolean isOrderConfirmed() {
        return !driver.findElements(orderConfirmation).isEmpty()
            && driver.findElement(orderConfirmation).isDisplayed();
    }

    private String getEmailBrowserValidationMessage() {
        String message = driver.findElement(emailInput).getDomProperty("validationMessage");
        return message == null ? "" : message.trim();
    }
}
