package crm.ru.ui.tests;

import com.codeborne.selenide.Selenide;
import crm.ru.ui.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class EmptyUsernameTest extends BaseUiTest {

    @Test
    @Tag("UI")
    @Tag("Regress")
    @Description("Попытка авторизации с пустым полем логина")
    public void testEmptyUsername() {
        Selenide.open("", LoginPage.class)
                .setPasswordInput("admin")
                .clickLoginButtonWithWrongCred()
                .checkUsernameEmptyNotification();
    }
}


