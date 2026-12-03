package crm.ru.ui.tests;

import com.codeborne.selenide.Selenide;
import configs.ConfigsProvider;
import crm.ru.ui.pages.LoginPage;
import org.junit.jupiter.api.Test;

public class LogOutButtonTest extends BaseTest {

    @Test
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
