package tests.account;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AccountPage;
import tests.BaseTest;

public class AuthorizationTest extends BaseTest {
    @Test
    @DisplayName("Страница аккаунта отображает форму авторизации")
    void shouldDisplayLoginForm() {
        AccountPage accountPage = new AccountPage(driver)
            .open()
            .waitUntilLoginFormLoaded();
        assertAll(
            () -> assertEquals("Мой аккаунт", accountPage.getPageTitle()),
            () -> assertTrue(accountPage.isLoginFormVisible()),
            () -> assertTrue(accountPage.areLoginControlsVisible(),
                "Поля логина, пароля, запоминания и кнопка входа должны отображаться"),
            () -> assertTrue(accountPage.isLostPasswordLinkVisible(),
                "Ссылка восстановления пароля должна отображаться")
        );
    }

    @Test
    @DisplayName("Авторизация с неверными данными показывает ошибку")
    void shouldRejectInvalidCredentials() {
        AccountPage accountPage = new AccountPage(driver)
            .open()
            .waitUntilLoginFormLoaded()
            .loginExpectingError("missing_" + System.nanoTime(), "WrongPassword!123");
        assertAll(
            () -> assertFalse(accountPage.getErrorMessage().isBlank(),
                "Должно отображаться сообщение об ошибке авторизации"),
            () -> assertFalse(accountPage.isLoggedIn(),
                "Пользователь с неверными данными не должен войти")
        );
    }

    @Test
    @DisplayName("Пустая форма авторизации показывает ошибку обязательного поля")
    void shouldRejectEmptyLoginForm() {
        AccountPage accountPage = new AccountPage(driver)
            .open()
            .waitUntilLoginFormLoaded()
            .submitEmptyLoginForm();
        assertAll(
            () -> assertTrue(accountPage.getErrorMessage().contains("обязательно"),
                "Должно отображаться сообщение об обязательном поле"),
            () -> assertTrue(accountPage.isLoginFormVisible(),
                "После пустой отправки пользователь должен остаться на форме авторизации"),
            () -> assertFalse(accountPage.isLoggedIn(),
                "Пустая форма не должна приводить к авторизации")
        );
    }
}
