package tests.main_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CatalogPage;
import pages.HomePage;
import pages.ProductPage;
import tests.BaseTest;

public class HomePageNavigationTest extends BaseTest {
    @Test
    @DisplayName("Основное меню и подменю каталога содержат ожидаемые разделы")
    void shouldDisplayNavigationAndCatalogSubmenus() {
        HomePage homePage = new HomePage(driver)
            .open()
            .waitUntilLoaded();
        List<String> navigationItems = homePage.getPrimaryMenuItemsTexts();
        List<String> catalogCategories = homePage.hoverCatalogMenu().getCatalogCategoriesTexts();
        List<String> electronicsSubCategories = homePage
            .hoverElectronicsCategory()
            .getElectronicsSubCategoriesTexts();
        assertAll(
            () -> assertEquals(
                List.of("Главная", "Каталог", "Мой аккаунт", "Корзина", "Оформление заказа"),
                navigationItems,
                "Состав основного меню изменился"
            ),
            () -> assertEquals(
                List.of("Бытовая техника", "Электроника", "Книги", "Одежда"),
                catalogCategories,
                "Состав категорий каталога изменился"
            ),
            () -> assertEquals(
                List.of("Телефоны", "Планшеты", "Телевизоры", "Фото/видео", "Часы"),
                electronicsSubCategories,
                "Состав разделов электроники изменился"
            )
        );
    }

    @Test
    @DisplayName("Промо-блок категории открывает соответствующий каталог")
    void shouldOpenCategoryFromPromoBlock() {
        CatalogPage catalogPage = new HomePage(driver)
            .open()
            .waitUntilLoaded()
            .openPromoCategory("Книги");
        assertAll(
            () -> assertEquals("Книги", catalogPage.getPageTitle()),
            () -> assertTrue(catalogPage.getProductsCount() > 0,
                "В открытой категории должен быть хотя бы один товар")
        );
    }

    @Test
    @DisplayName("Нажатие на товар распродажи открывает его карточку")
    void shouldOpenSaleProductDetails() {
        ProductPage productPage = new HomePage(driver)
            .open()
            .waitUntilLoaded()
            .openFirstSaleProduct();
        assertEquals(productPage.getExpectedProductName(), productPage.getProductTitle(),
            "Должна открыться карточка выбранного товара");
    }
}
