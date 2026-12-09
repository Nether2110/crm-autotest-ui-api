package crm.ru.ui.tests;

import com.codeborne.selenide.Selenide;
import crm.ru.ui.pages.LoginPage;
import jdk.jfr.Description;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class WrongPasswordTest extends BaseUiTest {

    @Test
    @Tag("UI")
    @Tag("Regress")
    @Description("Проверка попытки авторизации с неверным паролем")
    public void testWrongPassword() {
        Selenide.open("", LoginPage.class)
                .setUsernameInput("admin")
                .setPasswordInput("admin1")
                .clickLoginButtonWithWrongCred()
                .checkWrongCredNotification();
    }
}
