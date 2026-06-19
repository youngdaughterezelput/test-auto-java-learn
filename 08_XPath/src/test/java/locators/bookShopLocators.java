package locators;

import org.openqa.selenium.By;

public class bookShopLocators {
    public static final By hrefAboutUs = By.xpath("//footer//a[normalize-space()='О магазине']");
    public static final By titleBestBook = By.xpath("//h1[normalize-space()='Бестселлеры']");
    public static final By searchFields = By.xpath("//*[@id='search-input']");
}
