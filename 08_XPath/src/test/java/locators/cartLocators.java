package locators;

import org.openqa.selenium.By;

public class cartLocators {
    public static final By newBooksTitle =
            By.xpath("//h1[normalize-space()='Новинки']");
    // все карточки книг в блоке новинок
    public static final By bookCards =
            By.xpath("//h1[.='Новинки']/following-sibling::div//div[contains(@class,'book')]");
    // кнопка внутри 2-й карточки
    public static final By secondBookOrderBtn =
            By.xpath("(//h1[.='Новинки']/following-sibling::div//button)[2]");

    // блок заказов
    public static final By ordersBlock = By.xpath("//*[@id='orders']/div");
    // добавленная книга внутри заказов
    public static final By addedBook = By.xpath("//*[@id='orders']/div/div");

    // итоговая сумма
    public static final By totalPrice = By.xpath("//*[@id='total']");
    // заголовок "Ваш заказ"
    public static final By orderHeader = By.xpath("//*[@id='order-info']//div[1]");

    public static final By cancelButton = By.xpath("//button[normalize-space()='Отменить']");

}
