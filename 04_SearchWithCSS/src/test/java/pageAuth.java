import org.openqa.selenium.WebDriver;

public class pageAuth {
    private final WebDriver driver;

    public pageAuth(WebDriver driver) {
        this.driver = driver;
    }
    public void open() {
        driver.get("https://qajava.skillbox.ru/module04/homework/auth/index.html");
    }
}
