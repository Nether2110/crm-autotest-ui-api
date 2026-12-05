package crm.ru.ui.tests;

import com.codeborne.selenide.Selenide;
import crm.ru.ui.pages.LoginPage;
import org.junit.jupiter.api.Test;

public class WrongPasswordTest extends BaseTest {

    @Test
    public void testWrongPassword() {
        Selenide.open("", LoginPage.class)
                .setUsernameInput("admin")
                .setPasswordInput("admin1")
                .clickLoginButtonWithWrongCred()
                .checkWrongCredNotification();
    }
}
