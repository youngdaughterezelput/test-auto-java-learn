package pages;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class CatalogPage extends BasePage {
    private static final String DEFAULT_CATALOG_URL =
        "https://intershop5.skillbox.ru/product-category/catalog/";

    private final By pageTitle = By.cssSelector("#title_bread_wrap h1.entry-title");
    private final By resultCount = By.cssSelector(".woocommerce-result-count");
    private final By sorting = By.cssSelector("form.woocommerce-ordering select[name='orderby']");
    private final By productCards = By.cssSelector(".wc-products ul.products > li.product");
    private final By productTitles = By.cssSelector(".wc-products a.collection_title h3");
    private final By productPrices = By.cssSelector(".wc-products li.product .price");
    private final By addToCartButtons = By.cssSelector(".wc-products li.product a.add_to_cart_button");
    private final By categories = By.cssSelector(".widget_product_categories ul.product-categories > li > a");
    private final By priceFilter = By.cssSelector(".widget_price_filter .price_slider_wrapper");
    private final By nextPage = By.cssSelector("nav.woocommerce-pagination a.next");
    private final By currentPage = By.cssSelector("nav.woocommerce-pagination .page-numbers.current");

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public CatalogPage open() {
        driver.get(System.getProperty("catalog.url", DEFAULT_CATALOG_URL));
        return this;
    }

    public CatalogPage waitUntilLoaded() {
        waitUntilPageReady();
        waitUntilVisible(pageTitle);
        waitUntilVisible(resultCount);
        waitUntilAllPresent(productCards);
        return this;
    }

    public String getPageTitle() {
        return getTextContent(driver.findElement(pageTitle));
    }

    public int getProductsCount() {
        return driver.findElements(productCards).size();
    }

    public String getResultCountText() {
        return getTextContent(driver.findElement(resultCount));
    }

    public boolean isSortingVisible() {
        return driver.findElement(sorting).isDisplayed();
    }

    public String getSelectedSortingOption() {
        return getTextContent(new Select(driver.findElement(sorting)).getFirstSelectedOption());
    }

    public List<String> getSortingOptions() {
        return new Select(driver.findElement(sorting)).getOptions().stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }

    public boolean isPriceFilterVisible() {
        return driver.findElement(priceFilter).isDisplayed();
    }

    public List<String> getCategoryNames() {
        return driver.findElements(categories).stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }

    public List<String> getProductTitles() {
        return driver.findElements(productTitles).stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }

    public boolean doAllProductsHaveTitleImageAndLink() {
        return driver.findElements(productCards).stream().allMatch(card ->
            !card.findElements(By.cssSelector("a.collection_title[href] h3")).isEmpty()
                && !card.findElements(By.cssSelector(".collection_combine img")).isEmpty()
        );
    }

    public int getProductsWithPriceCount() {
        return driver.findElements(productPrices).size();
    }

    public ProductPage openFirstProduct() {
        WebElement firstCard = waitUntilAllPresent(productCards).get(0);
        WebElement productLink = firstCard.findElement(By.cssSelector("a.collection_title"));
        String productName = getTextContent(productLink.findElement(By.cssSelector("h3")));
        scrollToElement(productLink);
        productLink.click();
        return new ProductPage(driver, productName).waitUntilLoaded();
    }

    public CartPage addAvailableProductToCart() {
        WebElement button = waitUntilAllPresent(addToCartButtons).stream()
            .filter(WebElement::isDisplayed)
            .findFirst()
            .orElseThrow(() -> new NoSuchElementException(
                "В каталоге нет доступного товара с кнопкой добавления в корзину"
            ));
        WebElement card = button.findElement(By.xpath("ancestor::li[contains(@class,'product')][1]"));
        String productName = getTextContent(card.findElement(By.cssSelector("a.collection_title h3")));

        scrollToElement(card);
        new Actions(driver).moveToElement(card).perform();
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
        wait.until(ExpectedConditions.attributeContains(button, "class", "added"));

        WebElement cartLink = wait.until(driver -> card.findElements(By.cssSelector("a.added_to_cart")).stream()
            .filter(WebElement::isDisplayed)
            .findFirst()
            .orElse(null));
        cartLink.click();
        return new CartPage(driver, productName).waitUntilLoaded();
    }

    public CatalogPage openCategory(String categoryName) {
        By categoryLink = By.xpath(
            "//div[contains(@class,'widget_product_categories')]//a[normalize-space()='"
                + categoryName + "']"
        );
        WebElement link = waitUntilClickable(categoryLink);
        scrollToElement(link);
        link.click();
        return new CatalogPage(driver).waitUntilLoaded();
    }

    public CatalogPage openNextPage() {
        WebElement firstProduct = waitUntilAllPresent(productCards).get(0);
        WebElement link = waitUntilClickable(nextPage);
        scrollToElement(link);
        link.click();
        wait.until(ExpectedConditions.stalenessOf(firstProduct));
        waitUntilLoaded();
        return this;
    }

    public int getCurrentPageNumber() {
        return Integer.parseInt(getTextContent(driver.findElement(currentPage)));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
