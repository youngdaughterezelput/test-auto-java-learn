package tests.account;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AccountPage;
import pages.RegistrationPage;
import tests.BaseTest;
import tests.TestUser;

public class AccountLifecycleTest extends BaseTest {
    @Test
    @DisplayName("Пользователь регистрируется, не может создать дубль и повторно авторизуется")
    void shouldRegisterRejectDuplicateAndLogin() {
        TestUser user = TestUser.unique();
        RegistrationPage registrationPage = new RegistrationPage(driver)
            .open()
            .waitUntilLoaded()
            .register(user.username(), user.email(), user.password());
        assertAll(
            () -> assertTrue(registrationPage.isRegistrationCompleted(),
                "Должно отображаться сообщение об успешной регистрации"),
            () -> assertTrue(registrationPage.isUserAuthenticated(),
                "После регистрации пользователь должен быть авторизован")
        );
        registrationPage.openAccount().logout();
        RegistrationPage duplicateRegistration = new RegistrationPage(driver)
            .open()
            .waitUntilLoaded()
            .registerExpectingError(user.username(), user.email(), user.password());
        assertFalse(duplicateRegistration.getErrorMessage().isBlank(),
            "Повторная регистрация должна завершиться сообщением об ошибке");
        AccountPage accountPage = new AccountPage(driver)
            .open()
            .waitUntilLoginFormLoaded()
            .login(user.username(), user.password());
        assertAll(
            () -> assertTrue(accountPage.isLoggedIn(), "Пользователь должен успешно авторизоваться"),
            () -> assertTrue(accountPage.getAccountContent().contains(user.username()),
                "После входа должно отображаться имя пользователя")
        );
    }
}
