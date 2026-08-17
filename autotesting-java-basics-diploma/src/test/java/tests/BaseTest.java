package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Locale;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        configureChromeDriver();
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,1000");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void configureChromeDriver() {
        if (System.getProperty("webdriver.chrome.driver") != null) {
            return;
        }
        String osName = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        boolean isWindows = osName.contains("win");
        Path driverPath = isWindows
            ? Path.of("drivers", "chromedriver.exe")
            : Path.of("drivers", "chromedriver");
        if (Files.exists(driverPath) && Files.isExecutable(driverPath)) {
            System.setProperty("webdriver.chrome.driver", driverPath.toAbsolutePath().toString());
            return;
        }
        WebDriverManager.chromedriver().setup();
    }
}
