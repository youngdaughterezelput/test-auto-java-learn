import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class registerTest {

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
    public void successfulRegistrationTest() {

        String expected = "Вам на почту skillbox@test.ru отправлено письмо";

        String actual = new RegisterPage(driver)
                .open()
                .fillName("FirstName")
                .fillEmail("skillbox@test.ru")
                .fillPassword("qwerty!123")
                .submit()
                .getResultText();

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void failedRegistrationTest() {
        String expected_title = "Введите имя";
        String actual = new RegisterPage(driver)
                .open()
                .submit()
                .getErrorTitle();
        Assert.assertEquals(expected_title, actual);
    }
}
