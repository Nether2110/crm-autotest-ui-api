package crm.ru.ui.tests;

import com.codeborne.selenide.Selenide;
import crm.ru.ui.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class LogInWithCorrectCredsTest extends BaseUiTest {

    @Test
    @Tag("UI")
    @Tag("Regress")
    @Description("Проверка авторизации с верными данными")
    public void test() {
        Selenide.open("", LoginPage.class)
                .setUsernameInput("admin")
                .setPasswordInput("admin")
                .clickLoginButton()
                .clickOpenHeaderDropDown()
                .clickUserView()
                .checkUserName("admin");
    }
}
