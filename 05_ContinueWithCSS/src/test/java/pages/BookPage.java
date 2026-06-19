package pages;

import org.openqa.selenium.By;

public class BookPage {
    //1
    public static final By LOCATOR_ABOUT_US = By.cssSelector("[test-info='about-us']");
    public static final By LOCATOR_EMPTY_HREF = By.cssSelector("a[href='']");
    public static final By LOCATOR_SELECTED_OPTIONS = By.cssSelector("option[selected]");
    public static final By LOCATOR_BOOK_PRICE = By.cssSelector("div.book-price");
    public static final By LOCATOR_BOOK_BUTTONS = By.cssSelector("button[class^='book']");
    public static final By LOCATOR_CLASS_ENDS_WITH_MAIN = By.cssSelector("[class$='main']");
    public static final By LOCATOR_MENU_LINKS = By.cssSelector("a[class*='menu']");

    //2
    public static final By LOCATOR_FOOTER_DIVS = By.cssSelector("footer#footer > div");
    public static final By LOCATOR_AFTER_GENRES = By.cssSelector("li#genres + *");
    public static final By LOCATOR_AFTER_FILTER_CONTAINER = By.cssSelector("div.filter-container ~ *");

    private BookPage() {
        throw new UnsupportedOperationException("Utility class");
    }

}
