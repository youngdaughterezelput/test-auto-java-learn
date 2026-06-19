import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class page_module4task4 {
    private WebDriver driver;
    private WebDriverWait wait;

    public page_module4task4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private static final By FIO_FIELD = By.cssSelector(".form-input.fio");
    private static final By STREET_FIELD = By.cssSelector(".form-input.street");
    private static final By HOUSE_FIELD = By.cssSelector(".form-input.house");
    private static final By FLAT_FIELD = By.cssSelector(".form-input.flat");
    private static final By DATE_FIELD = By.cssSelector(".form-input.date");

    public page_module4task4 open(){
        driver.get("https://qajava.skillbox.ru/module04/lesson3/index.html");
        return this;
    }

    public boolean verifyFioIsDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(FIO_FIELD));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public page_module4task4 fillFio(String fio) {
        driver.findElement(FIO_FIELD).sendKeys(fio);
        return this;
    }

    public boolean verifyStreetIsDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(STREET_FIELD));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public page_module4task4 fillStreet(String street) {
        driver.findElement(STREET_FIELD).sendKeys(street);
        return this;
    }


    public boolean verifyHouseIsDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(HOUSE_FIELD));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public page_module4task4 fillHouse(String house) {
        driver.findElement(HOUSE_FIELD).sendKeys(house);
        return this;
    }


    public boolean verifyFlatIsDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(FLAT_FIELD));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public page_module4task4 fillFlat(String flat) {
        driver.findElement(FLAT_FIELD).sendKeys(flat);
        return this;
    }


    public boolean verifyDateIsDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(DATE_FIELD));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public page_module4task4 fillDate(String date) {
        driver.findElement(DATE_FIELD).sendKeys(date);
        return this;
    }

    //Проверим, что поля заполнены
    public String getFioValue() {
        return driver.findElement(FIO_FIELD).getAttribute("value");
    }

    public String getStreetValue() {
        return driver.findElement(STREET_FIELD).getAttribute("value");
    }
    public String getHouseValue() {
        return driver.findElement(HOUSE_FIELD).getAttribute("value");
    }

    public String getFlatValue() {
        return driver.findElement(FLAT_FIELD).getAttribute("value");
    }

    public String getDateValue() {
        return driver.findElement(DATE_FIELD).getAttribute("value");
    }

    public page_module4task4 assertAllFieldsAreFilled() {
        assertFieldIsNotEmpty("ФИО", getFioValue());
        assertFieldIsNotEmpty("Улица", getStreetValue());
        assertFieldIsNotEmpty("Дом", getHouseValue());
        assertFieldIsNotEmpty("Квартира", getFlatValue());
        assertFieldIsNotEmpty("Дата", getDateValue());
        return this;
    }

    public void assertFieldIsNotEmpty(String fieldName, String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new AssertionError("Поле '" + fieldName + "' не заполнено");
        }
    }
}
