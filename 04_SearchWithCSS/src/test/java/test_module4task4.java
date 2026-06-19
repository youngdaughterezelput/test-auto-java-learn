import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class test_module4task4 {
    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void test_displayed_input_form(){
        page_module4task4 page = new page_module4task4(driver).open();
        Assert.assertEquals("Поле FIO_FIELD отсутствуют или не отображаются", true, page.verifyFioIsDisplayed());
        Assert.assertEquals("Поле STREET_FIELD отсутствуют или не отображаются", true, page.verifyStreetIsDisplayed());
        Assert.assertEquals("Поле HOUSE_FIELD отсутствуют или не отображаются", true, page.verifyHouseIsDisplayed());
        Assert.assertEquals("Поле FLAT_FIELD отсутствуют или не отображаются", true, page.verifyFlatIsDisplayed());
        Assert.assertEquals("Поле DATE_FIELD отсутствуют или не отображаются", true, page.verifyDateIsDisplayed());
    }

    @Test
    public void test_positive_input_form(){
        new page_module4task4(driver)
                .open()
                .fillFio("Ф И О")
                .fillStreet("ул Красная")
                .fillHouse("59")
                .fillFlat("32")
                .fillDate("26.01.2026")
                .assertAllFieldsAreFilled();
    }
}
