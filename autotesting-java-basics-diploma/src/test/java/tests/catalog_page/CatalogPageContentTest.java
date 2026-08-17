package tests.catalog_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CatalogPage;
import tests.BaseTest;

public class CatalogPageContentTest extends BaseTest {
    @Test
    @DisplayName("Каталог отображает товары и основные элементы управления")
    void shouldDisplayProductsAndCatalogControls() {
        CatalogPage catalogPage = new CatalogPage(driver).open().waitUntilLoaded();
        assertAll(
            () -> assertEquals("Каталог", catalogPage.getPageTitle()),
            () -> assertTrue(catalogPage.getProductsCount() > 0, "В каталоге должны отображаться товары"),
            () -> assertTrue(catalogPage.getResultCountText().matches(".*\\d+.*из.*\\d+.*"),
                "Должно отображаться количество найденных товаров"),
            () -> assertTrue(catalogPage.isSortingVisible(), "Список сортировки должен отображаться"),
            () -> assertEquals("Обычная сортировка", catalogPage.getSelectedSortingOption()),
            () -> assertTrue(catalogPage.getSortingOptions().containsAll(List.of(
                "Обычная сортировка", "По популярности", "По отзывам", "Последние",
                "По возрастанию цены", "По убыванию цены"
            )), "Должны быть доступны основные варианты сортировки"),
            () -> assertTrue(catalogPage.getCategoryNames().containsAll(List.of(
                "Бытовая техника", "Электроника", "Книги", "Одежда"
            )), "Боковое меню должно содержать основные категории"),
            () -> assertTrue(catalogPage.isPriceFilterVisible(), "Фильтр цены должен отображаться")
        );
    }

    @Test
    @DisplayName("Карточки каталога содержат название, изображение и ссылку на товар")
    void shouldDisplayCompleteProductCards() {
        CatalogPage catalogPage = new CatalogPage(driver).open().waitUntilLoaded();
        assertAll(
            () -> assertEquals(catalogPage.getProductsCount(), catalogPage.getProductTitles().size(),
                "У каждого товара должно быть название"),
            () -> assertTrue(catalogPage.getProductTitles().stream().noneMatch(String::isBlank),
                "Названия товаров не должны быть пустыми"),
            () -> assertTrue(catalogPage.doAllProductsHaveTitleImageAndLink(),
                "У каждой карточки должны быть название, изображение и ссылка"),
            () -> assertTrue(catalogPage.getProductsWithPriceCount() > 0,
                "Хотя бы у одного товара должна отображаться цена")
        );
    }
}
