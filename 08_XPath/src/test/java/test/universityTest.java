package test;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import locators.universityLocators;
import pages.universityPage;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class universityTest {

    private WebDriver driver;
    private universityPage universityPage;

    @BeforeAll
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        universityPage = new universityPage(driver);
    }

    @AfterAll
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @BeforeEach
    public void navigateToPage() {
        universityPage.open();
    }

    @Test
    @DisplayName("Проверка: заголовок пятого курса видим")
    public void testFifthCourseTitleIsVisible() {
        assertTrue(
                universityPage.isElementVisible(universityLocators.FIFTH_COURSE_TITLE),
                "Заголовок пятого курса должен быть видим"
        );
    }

    @Test
    @DisplayName("Проверка: учебный период последнего курса видим")
    public void testLastCoursePeriodIsVisible() {
        assertTrue(
                universityPage.isElementVisible(universityLocators.LAST_COURSE_PERIOD),
                "Учебный период последнего курса должен быть видим"
        );
    }

    @Test
    @DisplayName("Проверка: найдены все div-родители ссылок с href='#'")
    public void testDivsParentLinkHashExist() {
        int count = universityPage.countElements(universityLocators.DIVS_PARENT_LINK_HASH);
        assertTrue(count > 0, "Должны существовать div-родители для ссылок с href='#'");
    }

    @Test
    @DisplayName("Проверка: пятый div-родитель ссылки с href='#' видим")
    public void testFifthDivParentLinkHashIsVisible() {
        assertTrue(
                universityPage.isElementVisible(universityLocators.FIFTH_DIV_PARENT_LINK_HASH),
                "Пятый div-родитель ссылки с href='#' должен быть видим"
        );
    }

    @Test
    @DisplayName("Проверка: найдены родительские элементы заголовка 'Все курсы'")
    public void testAllParentsOfAllCoursesExist() {
        int count = universityPage.countElements(universityLocators.ALL_PARENTS_OF_ALL_COURSES);
        assertTrue(count >= 3, "Должны существовать родительские элементы заголовка 'Все курсы'");
    }
}