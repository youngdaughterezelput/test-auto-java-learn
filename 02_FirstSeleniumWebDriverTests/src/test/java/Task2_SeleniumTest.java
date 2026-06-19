import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2_SeleniumTest {

    @Test
    public void firstTest(){
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module01/");
        driver.findElement(By.name("name")).sendKeys("Тестер");
        driver.findElement(By.className("button")).click();
        String actualResult = driver.findElement(By.className("start-screen__res")).getText();
        String expectedResult = "Привет, Тестер!";
        Assert.assertEquals(expectedResult, actualResult);
        driver.quit();
    }

}
