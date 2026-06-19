import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.Assert.assertNotNull;

public class BookShopTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.navigate().to("https://qajava.skillbox.ru");
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void findElements() {
        WebElement feedBackLink = driver.findElement(By.cssSelector("#footer > div:nth-child(1) > a"));
        assertNotNull(String.valueOf(feedBackLink), "Ссылка Обратная связь не найдена");
        WebElement preorderBtn = driver.findElement(By.cssSelector("#footer > div:nth-child(2) > a"));
        assertNotNull(String.valueOf(preorderBtn), "Ссылка Предзказы не найдена");
        WebElement addToCartButton = driver.findElement(By.cssSelector("body > div > div:nth-child(2) > div:nth-child(1) > div.book-price > button"));
        assertNotNull(String.valueOf(addToCartButton), "Кнопка 'В корзину' у первой книги не найдена");
        WebElement cartCount = driver.findElement(By.id("cart_count"));
        assertNotNull(String.valueOf(cartCount), "Элемент с количеством товаров в корзине не найден");
        WebElement booksMenu = driver.findElement(By.id("genres"));
        assertNotNull(String.valueOf(booksMenu), "Пункт меню 'Книги' не найден");
        WebElement searchInput = driver.findElement(By.cssSelector("#search-input"));
        assertNotNull(String.valueOf(searchInput), "Поле поиска не найдено");
    }

    @Test
    public void searchBook() {
        List<WebElement> bookInfoElements = driver.findElements(By.className("book-info"));
        assertEquals(15, bookInfoElements.size(),
                "Ожидалось 15 элементов с классом 'book-info', но найдено: " + bookInfoElements.size());
    }

}
