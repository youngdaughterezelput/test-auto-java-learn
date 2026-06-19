import org.junit.After;
import org.junit.Before;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

class CinemaCheckerTest {

    private static WebDriver driver;
    private static final String BASE_URL = "https://lm.skillbox.cc/qa_tester/module07/practice3/";

    @BeforeAll
    public static void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @BeforeEach
    void refreshPage() {
        driver.get(BASE_URL);
    }

    @AfterAll
    public static void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            System.err.println("Failed to quit WebDriver: " + e.getMessage());
        }
    }

    private WebElement waitForElement(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    @Test
    void checkFieldsOnCinema() {
        String favoriteFilms = "Интерстеллар, Матрица";
        String favoriteSerials = "Черное зеркало, Острые козырьки";

        waitForElement(By.id("films")).sendKeys(favoriteFilms);
        waitForElement(By.id("serials")).sendKeys(favoriteSerials);

        waitForElement(By.id("save")).click();
        waitForElement(By.id("two")).click();
        waitForElement(By.id("save")).click();
        waitForElement(By.id("ok")).click();

        assertEquals(favoriteFilms, driver.findElement(By.id("best_films")).getText().trim());
        assertEquals(favoriteSerials, driver.findElement(By.id("best_serials")).getText().trim());
    }

    @Test
    void checkEmptyScenario_cssSelector() {
        waitForElement(By.id("films")).sendKeys("");
        waitForElement(By.id("serials")).sendKeys("");

        waitForElement(By.id("save")).click();
        waitForElement(By.id("two")).click();
        waitForElement(By.id("save")).click();
        waitForElement(By.id("ok")).click();

        assertEquals("", driver.findElement(By.id("best_films")).getText().trim());
        assertEquals("", driver.findElement(By.id("best_serials")).getText().trim());
    }

    @Test
    void checkSpecialChars_XPath() {
        String specialFilms = "!@#$% «Матрица»";
        String specialSerials = "«Черное зеркало»; 12345";

        waitForElement(By.xpath("//*[@id='films']")).sendKeys(specialFilms);
        waitForElement(By.xpath("//*[@id='serials']")).sendKeys(specialSerials);

        waitForElement(By.id("save")).click();
        waitForElement(By.id("two")).click();
        waitForElement(By.id("save")).click();
        waitForElement(By.id("ok")).click();

        assertEquals(specialFilms, driver.findElement(By.id("best_films")).getText().trim());
        assertEquals(specialSerials, driver.findElement(By.id("best_serials")).getText().trim());
    }

    @Test
    void check_Special_Chars_with_optional_pattern() {
        String base_input_one = "!@#$%^&*()_+-=[]{}|;:,.<>?/'«»—–°§±№ Матрица 12345";
        String base_input_two = "!@#$%^&*()_+-=[]{}|;:,.<>?/'«»—–°§±№ Матрица 12345";

        waitForElement(By.cssSelector("#films")).sendKeys(base_input_one);
        waitForElement(By.cssSelector("#serials")).sendKeys(base_input_two);

        waitForElement(By.cssSelector("#save")).click();

        waitForElement(By.id("two")).click();
        waitForElement(By.xpath("//*[@id=\"save\"]")).click();
        waitForElement(By.cssSelector("#ok")).click();

        //Сравнить полученные значения с ожидаемыми
        String base_output_one = driver.findElement(By.cssSelector("#best_films")).getText();
        String base_output_two = driver.findElement(By.cssSelector("#best_serials")).getText();

        assertEquals(base_input_one, base_output_one);
        assertEquals(base_input_two, base_output_two);
    }

    void checkPageHeader() {
        String expected = "Поделитесь списком ваших фаворитов";

        WebElement header = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"prev\"]/div[1]/p")));

        assertEquals(expected, header.getText().trim(),
                "Заголовок страницы некорректный");
    }

    @Test
    void check_cancel_btn() {
        String base = "!@#$%^&*()_+-=[]{}|;:,.<>?/'«»—–°§±№ Матрица 12345";
        waitForElement(By.cssSelector("#films")).sendKeys(base);
        waitForElement(By.cssSelector("#serials")).sendKeys(base);
        waitForElement(By.id("two")).click();
        waitForElement(By.cssSelector("#save")).click();
        waitForElement(By.xpath("//*[@id=\"no\"]")).click();
        checkPageHeader();
    }

    @Test
    void cancel_btn_not_save_data_in_fields(){
        String base = "!@#$%^&*()_+-=[]{}|;:,.<>?/'«»—–°§±№ Матрица 12345";
        waitForElement(By.cssSelector("#films")).sendKeys(base);
        waitForElement(By.cssSelector("#serials")).sendKeys(base);
        waitForElement(By.id("save")).click();
        waitForElement(By.cssSelector("#two")).click();
        waitForElement(By.xpath("//*[@id=\"save\"]")).click();
        waitForElement(By.id("no")).click();
        String filmsResult = driver.findElement(By.id("best_films")).getText().trim();
        String serialsResult = driver.findElement(By.id("best_serials")).getText().trim();

        assertEquals("", filmsResult, "Фильмы не должны сохраниться после отмены");
        assertEquals("", serialsResult, "Сериалы не должны сохраниться после отмены");
    }

    @Test
    void check_using_delete_btn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String key_fields_one = "Matrix";
        String key_fields_two = "Matrix_Serials";
        waitForElement(By.cssSelector("#films")).sendKeys(key_fields_one);
        waitForElement(By.cssSelector("#page_1 > div:nth-child(1) > a")).click();
        waitForElement(By.cssSelector("#serials")).sendKeys(key_fields_two);
        waitForElement(By.cssSelector("#page_1 > div:nth-child(2) > a")).click();
        String filmsResult = driver.findElement(By.xpath("//*[@id=\"films\"]")).getText().trim();
        String serialsResult = driver.findElement(By.xpath("//*[@id=\"serials\"]")).getText().trim();

        assertEquals("", filmsResult, "Фильмы не должны сохраниться после очисткой кнопкой");
        assertEquals("", serialsResult, "Сериалы не должны сохраниться ппосле очисткой кнопкой");
    }
}

//используя BeforeEach/AfterEach = 24 s
//Рефракторинг на All , но с использованием BeforeEach для рестарта страницы перед каждым запуском теста = 4 s 91 ms