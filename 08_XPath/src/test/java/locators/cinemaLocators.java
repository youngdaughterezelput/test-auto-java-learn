package locators;

import org.openqa.selenium.By;

public class cinemaLocators {
    public static By prevSliderBtn = By.xpath("//span[contains(@class,'da-arrows-prev')]");
    public static By learnMoreSlider = By.xpath("//a[contains(@class,'da-link') and contains(@class,'button')]");
    public static By inactiveFilters = By.xpath("//ul[contains(@class,'nav nav-pills')]//li[not(contains(@class,'active'))]");
    public static By buttonsAll = By.xpath("//*[starts-with(@class,'button')]");
    public static By subscribeNowBtn = By.xpath("//*[contains(text(),'Подписаться сейчас')]");
    public static By clientImages = By.xpath("//*[@id='clint-slider']//img");
    public static By pricesAfterAmateur = By.xpath("//*[@id='price']/div/div[2]/div[position() > 1]//*[contains(text(),'₽')]");
    public static By formInputsBeforeMsg = By.xpath("//*[@id='comment']/preceding::input");
}
