package tests.account;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.RegistrationPage;
import tests.BaseTest;
import tests.TestUser;

public class RegistrationTest extends BaseTest {
    @Test
    @DisplayName("Страница регистрации отображает обязательные элементы формы")
    void shouldDisplayRegistrationForm() {
        RegistrationPage registrationPage = new RegistrationPage(driver)
            .open()
            .waitUntilLoaded();
        assertAll(
            () -> assertEquals("Регистрация", registrationPage.getPageTitle()),
            () -> assertTrue(registrationPage.isRegistrationFormVisible()),
            () -> assertTrue(registrationPage.areRegistrationControlsVisible(),
                "Поля имени, email, пароля и кнопка регистрации должны отображаться")
        );
    }

    @Test
    @DisplayName("Форма регистрации не отправляется с некорректным email")
    void shouldRejectInvalidEmail() {
        TestUser user = TestUser.unique();
        RegistrationPage registrationPage = new RegistrationPage(driver)
            .open()
            .waitUntilLoaded()
            .submitInvalidEmail(user.username(), "invalid-email", user.password());
        assertAll(
            () -> assertFalse(registrationPage.getEmailValidationMessage().isBlank(),
                "Браузер должен сообщить о некорректном формате email"),
            () -> assertTrue(registrationPage.isRegistrationFormVisible(),
                "Пользователь должен остаться на форме регистрации")
        );
    }

}
