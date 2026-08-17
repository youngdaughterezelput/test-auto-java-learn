package tests.main_page;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.SearchResultsPage;
import tests.BaseTest;

public class HomePageSearchTest extends BaseTest {
    @Test
    @DisplayName("Поиск с главной страницы показывает товары по запросу")
    void shouldFindProductsByQuery() {
        String query = "iPad";
        SearchResultsPage resultsPage = new HomePage(driver)
            .open()
            .waitUntilLoaded()
            .searchFor(query);
        List<String> productTitles = resultsPage.getProductTitles();
        assertAll(
            () -> assertTrue(resultsPage.getPageTitle().contains(query),
                "Заголовок результатов должен содержать поисковый запрос"),
            () -> assertTrue(!productTitles.isEmpty(), "Поиск должен вернуть хотя бы один товар"),
            () -> assertTrue(productTitles.stream().allMatch(title ->
                    title.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))),
                "Названия найденных товаров должны соответствовать запросу")
        );
    }
}
