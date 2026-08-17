package pages;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    private static final String DEFAULT_HOME_PAGE_URL = "https://intershop5.skillbox.ru/";

    private final By siteBranding = By.id("site-branding");
    private final By primaryMenu = By.id("menu-primary-menu");
    private final By primaryMenuItems = By.cssSelector("#menu-primary-menu > li > a");
    private final By catalogMenuItem = By.cssSelector("#menu-primary-menu > li.menu-item-has-children");
    private final By catalogCategories = By.cssSelector("#menu-primary-menu > li.menu-item-has-children > ul.sub-menu > li > a");
    private final By electronicsCategory = By.cssSelector("a[href*='/product-category/catalog/electronics/']");
    private final By electronicsSubCategories = By.cssSelector("a[href*='/product-category/catalog/electronics/'] + ul.sub-menu li > a");
    private final By searchField = By.cssSelector("form.searchform input[name='s']");
    private final By searchButton = By.cssSelector("form.searchform button[type='submit']");
    private final By promoCategories = By.id("promo-section1");
    private final By saleSection = By.id("product1");
    private final By saleSectionTitle = By.cssSelector("#product1 h2.prod-title");
    private final By saleProductCards = By.cssSelector("#product1 ul.new-prod-slide li.slick-slide:not(.slick-cloned)");
    private final By activeSaleAddToCartButtons = By.cssSelector(
        "#product1 li.slick-slide.slick-active:not(.slick-cloned) a.add_to_cart_button"
    );
    private final By newArrivalsSection = By.id("product2");
    private final By newArrivalsTitle = By.cssSelector("#product2 h2.prod-title");
    private final By topFooter = By.id("top-footer");
    private final By contactInfoTitle = By.xpath("//div[@id='top-footer']//h1[normalize-space()='Контактная информация']");
    private final By sitePagesTitle = By.xpath("//div[@id='top-footer']//h1[normalize-space()='Страницы сайта']");
    private final By backToTopButton = By.id("ak-top");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(System.getProperty("base.url", DEFAULT_HOME_PAGE_URL));
        return this;
    }

    public HomePage waitUntilLoaded() {
        waitUntilPageReady();
        waitUntilVisible(primaryMenu);
        waitUntilVisible(saleSectionTitle);
        return this;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isPrimaryMenuVisible() {
        return driver.findElement(primaryMenu).isDisplayed();
    }

    public boolean isSiteBrandingVisible() {
        return driver.findElement(siteBranding).isDisplayed();
    }

    public boolean isPromoCategoriesVisible() {
        return driver.findElement(promoCategories).isDisplayed();
    }

    public boolean isSaleSectionVisible() {
        return driver.findElement(saleSection).isDisplayed();
    }

    public String getSaleSectionTitle() {
        return getTextContent(driver.findElement(saleSectionTitle));
    }

    public int getSaleProductsCount() {
        return driver.findElements(saleProductCards).size();
    }

    public boolean isNewArrivalsSectionVisible() {
        return driver.findElement(newArrivalsSection).isDisplayed();
    }

    public String getNewArrivalsTitle() {
        return getTextContent(driver.findElement(newArrivalsTitle));
    }

    public List<String> getPrimaryMenuItemsTexts() {
        return driver.findElements(primaryMenuItems)
            .stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }

    public HomePage hoverCatalogMenu() {
        new Actions(driver)
            .moveToElement(driver.findElement(catalogMenuItem))
            .perform();
        return this;
    }

    public List<String> getCatalogCategoriesTexts() {
        return driver.findElements(catalogCategories)
            .stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }

    public HomePage hoverElectronicsCategory() {
        new Actions(driver)
            .moveToElement(driver.findElement(electronicsCategory))
            .perform();
        return this;
    }

    public List<String> getElectronicsSubCategoriesTexts() {
        return driver.findElements(electronicsSubCategories)
            .stream()
            .map(this::getTextContent)
            .collect(Collectors.toList());
    }

    public SearchResultsPage searchFor(String query) {
        clearAndType(searchField, query);
        waitUntilClickable(searchButton).click();
        return new SearchResultsPage(driver).waitUntilLoaded();
    }

    public CatalogPage openPromoCategory(String categoryName) {
        By categoryLink = By.xpath(
            "//section[@id='promo-section1']//h4[normalize-space()='" + categoryName + "']/ancestor::a[1]"
        );
        WebElement link = waitUntilClickable(categoryLink);
        scrollToElement(link);
        link.click();
        return new CatalogPage(driver).waitUntilLoaded();
    }

    public ProductPage openFirstSaleProduct() {
        WebElement card = waitUntilAllPresent(saleProductCards).stream()
            .filter(this::containsProductLink)
            .findFirst()
            .orElseThrow(() -> new NoSuchElementException("В распродаже нет товара со ссылкой на карточку"));
        String productName = getTextContent(card.findElement(By.cssSelector("h3")));
        WebElement productLink = card.findElement(By.cssSelector("a[title]"));
        scrollToElement(productLink);
        productLink.click();
        return new ProductPage(driver, productName).waitUntilLoaded();
    }

    public CartPage addAvailableSaleProductToCart() {
        WebElement button = wait.until(driver -> driver.findElements(activeSaleAddToCartButtons).stream()
            .findFirst()
            .orElse(null));
        WebElement card = button.findElement(By.xpath("ancestor::li[1]"));
        String productName = getTextContent(card.findElement(By.cssSelector("h3")));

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

    private boolean containsProductLink(WebElement card) {
        return !card.findElements(By.cssSelector("h3")).isEmpty()
            && !card.findElements(By.cssSelector("a[title]")).isEmpty();
    }

    public HomePage scrollToFooter() {
        WebElement footer = driver.findElement(topFooter);
        scrollToElement(footer);
        waitUntilVisible(topFooter);
        return this;
    }

    public boolean isFooterVisible() {
        return driver.findElement(topFooter).isDisplayed();
    }

    public boolean hasContactInfoBlock() {
        return !driver.findElements(contactInfoTitle).isEmpty();
    }

    public boolean hasSitePagesBlock() {
        return !driver.findElements(sitePagesTitle).isEmpty();
    }

    public boolean isBackToTopButtonVisible() {
        return driver.findElement(backToTopButton).isDisplayed();
    }

    public HomePage clickBackToTop() {
        waitUntilClickable(backToTopButton).click();
        return this;
    }

    public boolean isPageScrolledToTop() {
        return wait.until(driver -> getVerticalScrollOffset() <= 1L);
    }
}
