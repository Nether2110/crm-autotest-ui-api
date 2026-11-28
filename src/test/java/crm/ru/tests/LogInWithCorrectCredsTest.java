package crm.ru.tests;

import com.codeborne.selenide.Selenide;
import crm.ru.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Test;

public class LogInWithCorrectCredsTest extends BaseTest {

    @Test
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
