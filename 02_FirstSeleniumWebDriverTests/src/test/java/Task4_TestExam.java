import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Task4_TestExam {
    private WebDriver driver;
    private WebDriverWait wait;

    private static FormData getTestFormData() {
        return new FormData(
                "Фамилия Имя Отчество",
                "test@test.test",
                "878789797977"
        );
    }

    //Чтобы убрать дублирование открытия
    @Before
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void HappyPath(){
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
        //Проверяем заголовок страницы
        String pageTitle = driver.getTitle();
        String expectedTitle = "Модуль 2. Домашнее задание";
        Assert.assertEquals(
                "Заголовок страницы не совпадает с ожидаемым",
                expectedTitle,
                pageTitle
        );
        WebElement nameField = driver.findElement(By.name("name"));
        Assert.assertTrue("Поле name не отображается", nameField.isDisplayed());
        nameField.sendKeys(getTestFormData().fullName);
        WebElement emailField = driver.findElement(By.name("email"));
        Assert.assertTrue("Поле email не отображается", emailField.isDisplayed());
        emailField.sendKeys(getTestFormData().email);
        WebElement phoneField = driver.findElement(By.name("phone"));
        Assert.assertTrue("Поле phone не отображается", phoneField.isDisplayed());
        phoneField.sendKeys(getTestFormData().phone);
        driver.findElement(By.className("button")).click();
        var actualResult = driver.findElement(By.className("start-screen__res")).getText();
        var expectedResult = "Здравствуйте, Фамилия Имя Отчество.\n" +
                "На вашу почту (test@test.test) отправлено письмо.\n" +
                "Наш сотрудник свяжется с вами по телефону: 878789797977.";
        Assert.assertEquals(expectedResult, actualResult);
    }
    @Test
    public void PathIfNameIsNull(){
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
        var emailField = driver.findElement(By.name("email"));
        var phoneField = driver.findElement(By.name("phone"));
        emailField.sendKeys(getTestFormData().email);
        phoneField.sendKeys(getTestFormData().phone);
        driver.findElement(By.className("button")).click();

        var resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("start-screen__res")));
        var actualResult = resultElement.getText();

        var expectedResult = "Здравствуйте, .\n" +
                "На вашу почту (test@test.test) отправлено письмо.\n" +
                "Наш сотрудник свяжется с вами по телефону: 878789797977.";
        Assert.assertEquals(expectedResult, actualResult);
    }
    @Test
    public void PathIfEmailIsNull(){
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
        var nameField = driver.findElement(By.name("name"));
        var phoneField = driver.findElement(By.name("phone"));
        var name = getTestFormData().fullName;
        nameField.sendKeys(name);
        var phone = getTestFormData().phone;
        phoneField.sendKeys(phone);
        driver.findElement(By.className("button")).click();

        var resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("start-screen__res")));
        var actualResult = resultElement.getText();

        var expectedResult = "Здравствуйте, " + name + ".\n" +
                "На вашу почту () отправлено письмо.\n" +
                "Наш сотрудник свяжется с вами по телефону: " + phone + ".";
        Assert.assertEquals(expectedResult, actualResult);
    }
    @Test
    public void PathIfPhoneIsNull(){
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
        var nameField = driver.findElement(By.name("name"));
        var emailField = driver.findElement(By.name("email"));
        var name = getTestFormData().fullName;
        nameField.sendKeys(name);
        var email = getTestFormData().email;
        emailField.sendKeys(email);
        driver.findElement(By.className("button")).click();

        var resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("start-screen__res")));
        var actualResult = resultElement.getText();

        var expectedResult = "Здравствуйте, " + name + ".\n" +
                "На вашу почту (" + email + ") отправлено письмо.\n" +
                "Наш сотрудник свяжется с вами по телефону: .";
        Assert.assertEquals(expectedResult, actualResult);
    }
    @Test
    public void PathIfAllFieldsISEmpty(){
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
        driver.findElement(By.className("button")).click();

        var resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("start-screen__res")));
        var actualResult = resultElement.getText();

        var expectedResult = "Здравствуйте, .\n" +
                "На вашу почту () отправлено письмо.\n" +
                "Наш сотрудник свяжется с вами по телефону: .";
        Assert.assertEquals(expectedResult, actualResult);
    }
    @Test
    public void PathWithFormAcceptsAnyInputFormat() {
        try {
            driver.navigate().to("https://lm.skillbox.cc/qa_tester/module02/homework1/");
            // Тестовые данные с разными форматами
            var name = "Иван [Astronaut] Иванов-Петров!@#$%^&*()_+{}|:<>?`~";
            var email = "user+тест_123@поддомен.example-тест.рф";
            var phone = "+7 (999) 123-45-67 / 88005553535 #123";

            driver.findElement(By.name("name")).sendKeys(name);
            driver.findElement(By.name("email")).sendKeys(email);
            driver.findElement(By.name("phone")).sendKeys(phone);

            driver.findElement(By.className("button")).click();

            var resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("start-screen__res")));
            var actualResult = resultElement.getText();

            var expectedResult = "Здравствуйте, " + name + ".\n" +
                    "На вашу почту (" + email + ") отправлено письмо.\n" +
                    "Наш сотрудник свяжется с вами по телефону: " + phone + ".";
            Assert.assertEquals(expectedResult, actualResult);

        } finally {
            driver.quit();
        }
    }

    //Освобождаем ресурсы
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

