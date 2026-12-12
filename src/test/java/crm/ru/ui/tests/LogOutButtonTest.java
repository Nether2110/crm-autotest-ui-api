package crm.ru.ui.tests;

import com.codeborne.selenide.Selenide;
import crm.ru.configs.ConfigsProvider;
import crm.ru.ui.pages.LoginPage;
import jdk.jfr.Description;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class LogOutButtonTest extends BaseUiTest {

    @Test
    @Tag("UI")
    @Tag("Regress")
    @Description("Проверка кнопки логаут")
    public void testLogOutButton() {
        Selenide.open("", LoginPage.class)
                .setUsernameInput(ConfigsProvider.ACCOUNT_CONFIG.adminLogin())
                .setPasswordInput(ConfigsProvider.ACCOUNT_CONFIG.adminPassword())
                .clickLoginButton()
                .clickOpenHeaderDropDown()
                .clickLogOutButton()
                .isLoginButtonVisible();

    }
}
