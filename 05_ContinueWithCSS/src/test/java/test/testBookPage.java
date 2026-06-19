package test;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BookPage;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static pages.BookPage.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class testBookPage {
    private static WebDriver driver;
    private static final String MAIN_PAGE_URL = "https://qajava.skillbox.ru/index.html";
    private static final String SEARCH_PAGE_URL = "https://qajava.skillbox.ru/search.html";

    @BeforeAll
    public static void setUp() {
        driver = new ChromeDriver();
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @BeforeEach
    public void navigateToMainPage() {
        driver.get(MAIN_PAGE_URL);
    }

    @Test
    @DisplayName("Тест 1.1: Поиск элемента по атрибуту test-info='about-us'")
    public void testLocatorAboutUs() {
        WebElement element = driver.findElement(LOCATOR_ABOUT_US);
        assertNotNull(element, "Элемент с атрибутом test-info='about-us' не найден");
        assertEquals("О магазине", element.getText().trim(), "Текст элемента не соответствует ожидаемому");
    }

    @Test
    @DisplayName("Тест 1.2: Поиск всех ссылок с пустым href")
    public void testLocatorEmptyHrefLinks() {
        List<WebElement> elements = driver.findElements(LOCATOR_EMPTY_HREF);
        assertTrue(elements.size() > 0, "Не найдено ни одной ссылки с пустым href");
        System.out.println("Найдено ссылок с пустым href: " + elements.size());
    }

    @Test
    @DisplayName("Тест 1.3: Поиск элементов <option> с атрибутом selected")
    public void testLocatorSelectedOptions() {
        driver.get(SEARCH_PAGE_URL); // Переходим на страницу поиска
        List<WebElement> elements = driver.findElements(LOCATOR_SELECTED_OPTIONS);
        assertTrue(elements.size() > 0, "Не найдено ни одного элемента <option> с атрибутом selected");
        System.out.println("Найдено элементов <option selected>: " + elements.size());
    }

    @Test
    @DisplayName("Тест 1.4: Поиск элемента <div class='book-price'>")
    public void testLocatorBookPrice() {
        WebElement element = driver.findElement(LOCATOR_BOOK_PRICE);
        assertNotNull(element, "Элемент <div class='book-price'> не найден");
    }

    @Test
    @DisplayName("Тест 1.5: Поиск кнопок с классом начинающимся на 'book'")
    public void testLocatorBookButtons() {
        List<WebElement> elements = driver.findElements(LOCATOR_BOOK_BUTTONS);
        assertTrue(elements.size() > 0, "Не найдено ни одной кнопки с классом начинающимся на 'book'");
        System.out.println("Найдено кнопок: " + elements.size());
    }

    @Test
    @DisplayName("Тест 1.6: Поиск элементов с классом заканчивающимся на 'main'")
    public void testLocatorClassEndsWithMain() {
        List<WebElement> elements = driver.findElements(LOCATOR_CLASS_ENDS_WITH_MAIN);
        assertTrue(elements.size() > 0, "Не найдено ни одного элемента с классом заканчивающимся на 'main'");
        System.out.println("Найдено элементов: " + elements.size());
    }

    @Test
    @DisplayName("Тест 1.7: Поиск ссылок с классом содержащим 'menu'")
    public void testLocatorMenuLinks() {
        List<WebElement> elements = driver.findElements(LOCATOR_MENU_LINKS);
        assertTrue(elements.size() > 0, "Не найдено ни одной ссылки с классом содержащим 'menu'");
        System.out.println("Найдено ссылок: " + elements.size());
    }

    @Test
    @DisplayName("Тест 2.1: Поиск всех <div> дочерних первого уровня у <footer id='footer'>")
    public void testLocatorFooterDivs() {
        List<WebElement> elements = driver.findElements(LOCATOR_FOOTER_DIVS);
        assertTrue(elements.size() > 0, "Не найдено ни одного <div> внутри <footer>");
        System.out.println("Найдено <div> внутри <footer>: " + elements.size());
    }

    @Test
    @DisplayName("Тест 2.2: Поиск элемента после <li id='genres'>")
    public void testLocatorAfterGenres() {
        WebElement element = driver.findElement(LOCATOR_AFTER_GENRES);
        assertNotNull(element, "Элемент после <li id='genres'> не найден");
        System.out.println("Найден элемент: " + element.getTagName());
    }

    @Test
    @DisplayName("Тест 2.3: Поиск элементов после <div class='filter-container'>")
    public void testLocatorAfterFilterContainer() {
        driver.get(SEARCH_PAGE_URL); // Переходим на страницу поиска
        List<WebElement> elements = driver.findElements(LOCATOR_AFTER_FILTER_CONTAINER);
        assertTrue(elements.size() > 0, "Не найдено ни одного элемента после <div class='filter-container'>");
        System.out.println("Найдено элементов после filter-container: " + elements.size());
    }
}
