package tests.main_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import tests.BaseTest;

public class HomePageContentTest extends BaseTest {
    @Test
    @DisplayName("Главная страница отображает шапку, категории и товарные секции")
    void shouldDisplayMainPageSections() {
        HomePage homePage = new HomePage(driver)
            .open()
            .waitUntilLoaded();
        assertAll(
            () -> assertTrue(homePage.getCurrentUrl().matches("https?://intershop5\\.skillbox\\.ru/"),
                "Должна открыться главная страница магазина"),
            () -> assertTrue(homePage.isSiteBrandingVisible(), "Логотип магазина должен отображаться"),
            () -> assertTrue(homePage.isPrimaryMenuVisible(), "Основное меню должно отображаться"),
            () -> assertTrue(homePage.isPromoCategoriesVisible(), "Промо-категории должны отображаться"),
            () -> assertTrue(homePage.isSaleSectionVisible(), "Секция распродажи должна отображаться"),
            () -> assertEquals("Распродажа", homePage.getSaleSectionTitle()),
            () -> assertTrue(homePage.getSaleProductsCount() > 0, "В распродаже должен быть хотя бы один товар"),
            () -> assertTrue(homePage.isNewArrivalsSectionVisible(), "Секция новых поступлений должна отображаться"),
            () -> assertEquals("Новые поступления", homePage.getNewArrivalsTitle())
        );
    }

    @Test
    @DisplayName("Футер доступен, а кнопка возврата прокручивает страницу наверх")
    void shouldDisplayFooterAndReturnToTop() {
        HomePage homePage = new HomePage(driver)
            .open()
            .waitUntilLoaded()
            .scrollToFooter();
        assertAll(
            () -> assertTrue(homePage.isFooterVisible(), "Футер должен отображаться"),
            () -> assertTrue(homePage.hasContactInfoBlock(), "Футер должен содержать блок контактов"),
            () -> assertTrue(homePage.hasSitePagesBlock(), "Футер должен содержать ссылки сайта"),
            () -> assertTrue(homePage.isBackToTopButtonVisible(), "Кнопка возврата наверх должна отображаться")
        );
        homePage.clickBackToTop();
        assertTrue(homePage.isPageScrolledToTop(), "Страница должна вернуться к началу");
    }
}
