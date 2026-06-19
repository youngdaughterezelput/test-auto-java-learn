package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class diaryLocatorsFind {
    private static WebDriver driver;
    private static WebDriverWait wait;

    // URL страницы
    private static final String url = "https://qa.skillbox.ru/module15/bignotes/#/statistic";

    // Центральная заметка
    private static By mainNoteTitleInput = By.cssSelector("[placeholder='Введите заголовок']");
    private static By mainNoteTextInput = By.cssSelector("[placeholder='Введите основной текст']");
    // Боковая панель: первая заметка
    private static By firstSidebarTitle = By.cssSelector("div.vb-content > div:first-child p.articlePreview__title");
    private static By firstSidebarText = By.cssSelector("div.vb-content > div:first-child p.articlePreview__text");
    // Центральная заметка для клика
    private static By mainNotePreview = By.cssSelector("div.articlePreview.pageStatistic__article");
    private static By deleteMainNoteBtn = By.cssSelector("div.pageArticle__buttons > button:nth-child(2)");
    private static By sidebarNoteItems = By.cssSelector("div.vb-content > div.articlePreview");


    public diaryLocatorsFind(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Открыть страницу
    public static void open() {
        driver.get(url);
    }

    // Кликнуть по первой центральной заметке
    public static void clickFirstMainNote() {
        WebElement note = wait.until(ExpectedConditions.elementToBeClickable(mainNotePreview));
        note.click();
    }

    // Получить заголовок центральной заметки
    public static String getMainNoteTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainNoteTitleInput))
                .getAttribute("value");
    }

    // Получить текст центральной заметки
    public static String getMainNoteText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mainNoteTextInput))
                .getAttribute("value");
    }

    // Получить заголовок первой заметки в боковой панели
    public static String getFirstSidebarTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstSidebarTitle)).getText();
    }

    // Получить текст первой заметки в боковой панели
    public static String getFirstSidebarText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstSidebarText)).getText();
    }

    public static void deleteMainNote() {
        WebElement mainNote = wait.until(ExpectedConditions.elementToBeClickable(mainNotePreview));
        mainNote.click();
        List<WebElement> deleteButtons = driver.findElements(deleteMainNoteBtn);
        if (!deleteButtons.isEmpty()) {
            deleteButtons.get(0).click(); // только первый
        }
    }

    public static boolean isSidebarEmpty() {
        return wait.until(driver -> driver.findElements(sidebarNoteItems).isEmpty());
    }
}
