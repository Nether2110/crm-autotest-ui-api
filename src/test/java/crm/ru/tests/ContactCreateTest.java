package crm.ru.tests;

import configs.ConfigsProvider;
import crm.ru.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;



public class ContactCreateTest extends BaseTest {
    @Test
    @Description("Создание контакта")
    public void ContactCreate() {
        String actualText = new LoginPage()
                .logIn(ConfigsProvider.ACCOUNT_CONFIG.adminLogin(), ConfigsProvider.ACCOUNT_CONFIG.adminLogin())
                .clickContactLink()
                .clickCreateContactButton()
                .setLastNameInput("qwerty")
                .clickSaveButton()
                .getContactName();

        Assertions.assertEquals("qwerty", actualText, "User Name не равен ожидаемому");
    }
}
