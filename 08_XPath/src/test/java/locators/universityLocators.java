package locators;

import org.openqa.selenium.By;

public class universityLocators {
    // Заголовок пятого курса
    public static final By FIFTH_COURSE_TITLE = By.xpath("(//main//div[3]/div)[6]//span[contains(.,'материал')]");
    /// ///////////
    /*private static final String PERIOD_TEXT = "contains(.,'месяц') or contains(.,'год') or contains(.,'недел')";
    public static final By LAST_COURSE_PERIOD =
            By.xpath("(//p[" + PERIOD_TEXT + "])[last()]");*/
    public static final By LAST_COURSE_PERIOD = By.xpath("(//p[contains(.,'мес') or contains(.,'год') or contains(.,'нед')])[last()]");

    public static final By DIVS_PARENT_LINK_HASH = By.xpath("//a[@href='#']/parent::div");

    // Пятый из таких div
    public static final By FIFTH_DIV_PARENT_LINK_HASH = By.xpath("(//a[@href='#'])[5]/parent::div");

    public static final By ALL_PARENTS_OF_ALL_COURSES =
            By.xpath("//*[normalize-space()='Все курсы']/ancestor::*");
}
