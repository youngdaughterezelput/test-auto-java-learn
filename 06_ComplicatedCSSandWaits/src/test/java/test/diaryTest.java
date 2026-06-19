package test;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.diaryLocatorsFind;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class diaryTest {
    WebDriver driver;
    diaryLocatorsFind notesPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        notesPage = new diaryLocatorsFind(driver);
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    @DisplayName("Проверка совпадения центральной заметки с первой заметкой боковой панели")
    public void testMainNoteMatchesSidebar() {
        // 1. Открываем страницу
        diaryLocatorsFind.open();

        // 2. Кликаем по первой центральной заметке
        diaryLocatorsFind.clickFirstMainNote();

        // 3. Сохраняем данные центральной заметки
        String mainTitle = diaryLocatorsFind.getMainNoteTitle();
        String mainText = diaryLocatorsFind.getMainNoteText();

        // 4. Проверяем, что данные совпадают с первой заметкой боковой панели
        assertEquals(mainTitle, diaryLocatorsFind.getFirstSidebarTitle(), "Заголовки не совпадают");
        assertEquals(mainText, diaryLocatorsFind.getFirstSidebarText(), "Тексты заметок не совпадают");
    }

    @Test
    @DisplayName("Удаление первой заметки и проверка пустой боковой панели")
    public void testDeleteFirstNote() {
        diaryLocatorsFind.open();
        diaryLocatorsFind.clickFirstMainNote();
        diaryLocatorsFind.deleteMainNote();
        assertTrue(diaryLocatorsFind.isSidebarEmpty(), "Боковая панель не пуста после удаления заметки");
    }
}

