package crm.ru.tests;

import configs.ConfigsProvider;
import crm.ru.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Test;
import utils.RandomUtils;


public class ContactCreateTest extends BaseTest {

    private final String lastName = RandomUtils.getRandomLastName();

    @Test
    @Description("Создание контакта")
    public void ContactCreate() {
        new LoginPage()
                .logIn(ConfigsProvider.ACCOUNT_CONFIG.adminLogin(), ConfigsProvider.ACCOUNT_CONFIG.adminLogin())
                .clickContactLink()
                .clickCreateContactButton()
                .setLastNameInput(lastName)
                .clickSaveButton()
                .checkLastName(lastName + "123");

    }
}
