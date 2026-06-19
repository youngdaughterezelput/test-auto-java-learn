package test;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static pages.SocksPage.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class testSocksPage {
    private static WebDriver driver;
    private WebDriverWait wait;

    private final String MAIN_PAGE_URL = "https://qajava.skillbox.ru/module05/auth/index.html/";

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
    @DisplayName("Тест 3.1: Поиск первого <h1> внутри секции")
    public void testLocatorFirstH1InSection() {
        WebElement element = driver.findElement(FIRST_H1_IN_SECTION);
        assertNotNull(element, "Первый элемент <h1> внутри секции не найден");
        assertEquals("h1", element.getTagName(), "Найденный элемент не является <h1>");
    }

    @Test
    @DisplayName("Тест 3.2: Поиск последнего <p> внутри формы")
    public void testLocatorLastPInForm() {
        WebElement element = driver.findElement(LAST_P_IN_FORM);
        assertNotNull(element, "Последний элемент <p> внутри формы не найден");
        assertEquals("p", element.getTagName(), "Найденный элемент не является <p>");
    }

    @Test
    @DisplayName("Тест 3.3: Поиск третьего дочернего элемента <body>")
    public void testLocatorThirdChildOfBody() {
        WebElement element = driver.findElement(THIRD_CHILD_OF_BODY);
        assertNotNull(element, "Третий дочерний элемент <body> не найден");
        System.out.println("Третий дочерний элемент: " + element.getTagName());
    }

    @Test
    @DisplayName("Тест 3.4: Поиск всех <a> которые являются первым элементом своего типа")
    public void testLocatorFirstOfTypeLinks() {
        List<WebElement> elements = driver.findElements(FIRST_OF_TYPE_LINKS);
        assertTrue(elements.size() > 0, "Не найдено ни одной ссылки <a> которая является первой своего типа");
        System.out.println("Найдено ссылок <a:first-of-type>: " + elements.size());
    }

    @Test
    @DisplayName("Тест 3.5 (необязательный): Вложенный поиск по :first-of-type")
    public void testLocatorNestedFirstOfType() {
        WebElement element = driver.findElement(FIRST_OF_TYPE_LINKS);
        assertNotNull(element, "Элемент не найден по вложенному локатору");
        List<WebElement> allElements = driver.findElements(NESTED_FIRST_OF_TYPE);
        assertEquals(1, allElements.size(), "По локатору найдено больше одного элемента");
        System.out.println("Найден уникальный элемент: <a> внутри вложенной структуры");
    }
}