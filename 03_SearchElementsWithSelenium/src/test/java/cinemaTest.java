import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cinemaTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void successfulLoginTest()
    {
        CinemaPage page = new CinemaPage(driver).open();
        Assert.assertTrue(
                "Поля email отсутствуют или не отображаются",
                page.fillEmail()
        );
        Assert.assertTrue(
                "Поля password отсутствуют или не отображаются",
                page.fillPassword()
        );
        Assert.assertTrue(
                "Поля submit password отсутствуют или не отображаются",
                page.fillSubmitPassword()
        );
    }
}
