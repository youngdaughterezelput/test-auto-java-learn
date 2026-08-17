package tests.catalog_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CatalogPage;
import pages.ProductPage;
import tests.BaseTest;

public class CatalogPageNavigationTest extends BaseTest {
    @Test
    @DisplayName("Нажатие на название товара открывает его карточку")
    void shouldOpenSelectedProductDetails() {
        ProductPage productPage = new CatalogPage(driver)
            .open()
            .waitUntilLoaded()
            .openFirstProduct();
        assertEquals(productPage.getExpectedProductName(), productPage.getProductTitle(),
            "Должна открыться карточка выбранного товара");
    }

    @Test
    @DisplayName("Категория из бокового меню открывает соответствующий список товаров")
    void shouldOpenCategoryFromSidebar() {
        CatalogPage categoryPage = new CatalogPage(driver)
            .open()
            .waitUntilLoaded()
            .openCategory("Книги");
        assertAll(
            () -> assertEquals("Книги", categoryPage.getPageTitle()),
            () -> assertTrue(categoryPage.getProductsCount() > 0,
                "В выбранной категории должны отображаться товары")
        );
    }

    @Test
    @DisplayName("Переход на следующую страницу каталога обновляет список товаров")
    void shouldOpenNextCatalogPage() {
        CatalogPage catalogPage = new CatalogPage(driver).open().waitUntilLoaded();
        List<String> firstPageProducts = catalogPage.getProductTitles();
        catalogPage.openNextPage();
        assertAll(
            () -> assertEquals(2, catalogPage.getCurrentPageNumber()),
            () -> assertTrue(catalogPage.getCurrentUrl().contains("/page/2/"),
                "URL должен соответствовать второй странице каталога"),
            () -> assertTrue(catalogPage.getProductsCount() > 0,
                "На второй странице должны отображаться товары"),
            () -> assertNotEquals(firstPageProducts, catalogPage.getProductTitles(),
                "После перехода список товаров должен измениться")
        );
    }
}
