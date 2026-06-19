import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task3_NullName {

    @Test
    public void firstTest(){
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module01/");
        driver.findElement(By.className("button")).click();
        String actualResult = driver.findElement(By.className("start-screen__res")).getText();
        String expectedResult = "Привет, !";
        Assert.assertEquals(expectedResult, actualResult);
        driver.quit();
    }
}
