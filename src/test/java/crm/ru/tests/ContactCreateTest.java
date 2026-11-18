package crm.ru.tests;

import configs.ConfigsProvider;
import crm.ru.pages.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/*
1)надо ли в тесте удалять созданного нового юзера, или это потом как то делается из базы, чтобы каждый раз не менять
данные новые?
2)как обойти логины, и сразу оказаться в мейнпейдже
 */

public class ContactCreateTest extends BaseTest {
    @Test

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
