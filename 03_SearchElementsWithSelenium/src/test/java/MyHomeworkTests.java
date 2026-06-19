import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyHomeworkTests {
    private WebDriver driver;
    private WebDriverWait wait;

    /* В этом классе можете описать тесты для домашнего задания */
    @Before
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.navigate().to("https://lm.skillbox.cc/qa_tester/module03/practice1/");
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void CheckElementsForShoesShop() {
        String pageTitle = driver.getTitle();
        String expectedTitle = "Модуль 3. Урок 2.";
        Assert.assertEquals(
                "Заголовок страницы не совпадает с ожидаемым",
                expectedTitle,
                pageTitle
        );
        WebElement titleField = driver.findElement(By.className("title"));
        Assert.assertTrue("Поле titleField не отображается", titleField.isDisplayed());
        WebElement subtitleField = driver.findElement(By.className("subtitle"));
        Assert.assertTrue("Поле subtitleField не отображается", subtitleField.isDisplayed());
        WebElement inputField = driver.findElement(By.cssSelector("body > div.main-content > div > div > div.info-wrapper > form > div > span"));
        Assert.assertTrue("Поле inputField не отображается", inputField.isDisplayed());
        String titleField_res_act = titleField.getText();
        String subtitleField_act = subtitleField.getText();
        String inputField_act = inputField.getText().trim();

        String titleField_res = "Магазин обуви";
        Assert.assertEquals(titleField_res, titleField_res_act);
        String subtitleField_res = "Мы продаём обувь с 34 по 44 размеры";
        Assert.assertEquals(subtitleField_res, subtitleField_act);

        String inputField_res = "ВАШ РАЗМЕР";
        if (inputField_act.equalsIgnoreCase(inputField_res)) {
            System.out.println("Текст совпадает!");
        } else {
            System.out.println("Ожидалось: '" + inputField_res + "', но получено: '" + inputField_act + "'");
        }
        Assert.assertEquals(inputField_res, inputField_act);

        //Check photos elements on page
        WebElement mainPhoto = driver.findElement(By.className("main-photo"));
        Assert.assertTrue("Поле mainPhoto не отображается", mainPhoto.isDisplayed());
        WebElement sideBarPhoto = driver.findElement(By.className("small-photo"));
        Assert.assertTrue("Поле sideBarPhoto не отображается", sideBarPhoto.isDisplayed());

        WebElement image = driver.findElement(By.cssSelector("img[src='img/boots-small-1.png']"));
        Assert.assertTrue("Картинка image не отображается", image.isDisplayed());

        WebElement checkField = driver.findElement(By.cssSelector("#size"));
        Assert.assertTrue("Поле checkField не отображается", checkField.isDisplayed());

        //Find btn
        WebElement checkBtn = driver.findElement(By.id("check-size-button"));
        Assert.assertTrue("Кнопка checkBtn не отображается", checkBtn.isDisplayed());
        String checkBtn_act = checkBtn.getText();
        String checkBtn_res = "ПРОВЕРИТЬ";
        Assert.assertEquals(checkBtn_res, checkBtn_act);
    }

    @Test
    public void CheckBtn_check_size_positiveForShoesShop() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().refresh();
        for (int size = 36; size <= 44; size++) {
            WebElement inputField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#size"))
            );
            Assert.assertNotNull(inputField);
            inputField.clear();
            inputField.sendKeys(String.valueOf(size));
            WebElement submitButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#check-size-button"))
            );
            Assert.assertNotNull(submitButton);
            if (!submitButton.isDisplayed() || !submitButton.isEnabled()) {
                throw new RuntimeException("Кнопка не видна или неактивна для проверки размера " + size);
            }

            submitButton.click();

            WebElement titleSizeSuccess =  driver.findElement(By.id("size-success"));
            Assert.assertTrue("Надпись titleSizeSuccess не отображается", titleSizeSuccess.isDisplayed());
            String titleSizeSuccess_act = titleSizeSuccess.getText();
            String titleSizeSuccess_res = "В нашем магазине есть обувь вашего размера";
            Assert.assertEquals(titleSizeSuccess_res, titleSizeSuccess_act);
        }
    }

    private void verifySizeErrorAppears(int size) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement inputField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#size")));
        Assert.assertNotNull(inputField);
        inputField.clear();
        inputField.sendKeys(String.valueOf(size));

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("#check-size-button")));
        Assert.assertNotNull(submitButton);
        submitButton.click();

        WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("size-error")));
        Assert.assertEquals("В нашем магазине нет обуви вашего размера", error.getText().trim());
    }

    @Test
    public void CheckBtn_check_input_rejects_negativeForShoesShop() {
        try{
            driver.navigate().refresh();
            for (int size : new int[]{-10, -1, 0, 1, 30, 45, 100}) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#size")));
                verifySizeErrorAppears(size);
            }
        }
        catch (Exception e){
            Assert.fail("Не были введены ожидаемые негативные значения: " + e.getMessage());
        }

    }
}
