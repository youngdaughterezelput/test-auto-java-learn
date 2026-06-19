/***import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyHomeworkTests {

    /* В этом классе можете описать тесты для домашнего задания */

   /*** private WebDriver driver;

    @Before
    public void setUp()
    {
        System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @After
    public void tearDown()
    {
        driver.quit();
    }
}***//***
***/

/*
Задание 1:
1)
section.header p:not(:first-child)
2)
div.text > a
3)
section > div.text:nth-of-type(2) > a

Задание 2:
// 1. input без атрибута id
By.cssSelector("input:not([id])")

// 2. p с классом начинающимся на "form" и НЕ заканчивающимся на "error"
By.cssSelector("p[class^='form']:not([class$='error'])")

// 3. Первый <p class="form-row"> внутри <div class="form-inner">
By.cssSelector("div.form-inner > p.form-row:first-child")

 */