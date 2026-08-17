package pages;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private static final String DEFAULT_CART_URL = "https://intershop5.skillbox.ru/cart/";

    private final By pageTitle = By.cssSelector(".page_header_wrap h2.entry-title");
    private final By cartForm = By.cssSelector("form.woocommerce-cart-form");
    private final By cartRows = By.cssSelector(".woocommerce-cart-form tr.cart_item");
    private final By cartProductNames = By.cssSelector(".woocommerce-cart-form .product-name a");
    private final By productPrice = By.cssSelector(".woocommerce-cart-form tr.cart_item .product-price");
    private final By productQuantity = By.cssSelector(".woocommerce-cart-form tr.cart_item input.qty");
    private final By productSubtotal = By.cssSelector(".woocommerce-cart-form tr.cart_item .product-subtotal");
    private final By removeProduct = By.cssSelector("a.remove");
    private final By couponInput = By.id("coupon_code");
    private final By applyCouponButton = By.cssSelector("button[name='apply_coupon']");
    private final By appliedCoupon = By.cssSelector(".cart_totals tr.cart-discount");
    private final By couponDiscount = By.cssSelector(".cart_totals tr.cart-discount td");
    private final By orderTotal = By.cssSelector(".cart_totals tr.order-total .amount");
    private final By checkoutButton = By.cssSelector(".wc-proceed-to-checkout a.checkout-button");
    private final By emptyCartMessage = By.cssSelector("p.cart-empty");
    private final By returnToShopButton = By.cssSelector("p.return-to-shop a.wc-backward");
    private final String addedProductName;

    public CartPage(WebDriver driver) {
        this(driver, null);
    }

    public CartPage(WebDriver driver, String addedProductName) {
        super(driver);
        this.addedProductName = addedProductName;
    }

    public CartPage open() {
        driver.get(System.getProperty("cart.url", DEFAULT_CART_URL));
        return this;
    }

    public CartPage waitUntilLoaded() {
        waitUntilPageReady();
        waitUntilVisible(pageTitle);
        wait.until(driver -> !driver.findElements(cartForm).isEmpty()
            || !driver.findElements(emptyCartMessage).isEmpty());
        return this;
    }

    public String getPageTitle() {
        return getTextContent(driver.findElement(pageTitle));
    }

    public String getAddedProductName() {
        return addedProductName;
    }

    public List<String> getProductNames() {
        return driver.findElements(cartProductNames).stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }

    public boolean isEmpty() {
        return !driver.findElements(emptyCartMessage).isEmpty();
    }

    public String getEmptyCartMessage() {
        return getTextContent(driver.findElement(emptyCartMessage));
    }

    public boolean isReturnToShopButtonVisible() {
        return driver.findElement(returnToShopButton).isDisplayed();
    }

    public CatalogPage returnToShop() {
        waitUntilClickable(returnToShopButton).click();
        return new CatalogPage(driver).waitUntilLoaded();
    }

    public int getProductsCount() {
        return driver.findElements(cartRows).size();
    }

    public BigDecimal getFirstProductPrice() {
        return parseMoney(driver.findElement(productPrice));
    }

    public int getFirstProductQuantity() {
        String value = driver.findElement(productQuantity).getDomProperty("value");
        return Integer.parseInt(value);
    }

    public BigDecimal getFirstProductSubtotal() {
        return parseMoney(driver.findElement(productSubtotal));
    }

    public BigDecimal getOrderTotal() {
        return parseMoney(driver.findElement(orderTotal));
    }

    public boolean isCouponFormVisible() {
        return driver.findElement(couponInput).isDisplayed()
            && driver.findElement(applyCouponButton).isDisplayed();
    }

    public CartPage applyCoupon(String couponCode) {
        clearAndType(couponInput, couponCode);
        waitUntilClickable(applyCouponButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(appliedCoupon));
        return this;
    }

    public boolean isCouponApplied(String couponCode) {
        String rowText = getTextContent(driver.findElement(appliedCoupon)).toLowerCase(Locale.ROOT);
        return rowText.contains(couponCode.toLowerCase(Locale.ROOT));
    }

    public BigDecimal getCouponDiscount() {
        return parseMoney(driver.findElement(couponDiscount)).abs();
    }

    public boolean isCheckoutButtonVisible() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    public CheckoutPage proceedToCheckout() {
        BigDecimal totalBeforeCheckout = getOrderTotal();
        waitUntilClickable(checkoutButton).click();
        return new CheckoutPage(driver, addedProductName, totalBeforeCheckout).waitUntilLoaded();
    }

    public CartPage removeFirstProduct() {
        WebElement row = waitUntilAllPresent(cartRows).get(0);
        row.findElement(removeProduct).click();
        wait.until(ExpectedConditions.stalenessOf(row));
        waitUntilVisible(emptyCartMessage);
        return this;
    }

}
