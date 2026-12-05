package crm.ru.ui.tests;

import configs.ConfigsProvider;
import crm.ru.ui.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Test;
import utils.RandomUtils;


public class ContactCreateTest extends BaseTest {

    private final String lastName = RandomUtils.getRandomLastName();

    @Test
    @Description("Создание контакта")
    public void ContactCreate() {
        new LoginPage()
                .logIn(ConfigsProvider.ACCOUNT_CONFIG.adminLogin(), ConfigsProvider.ACCOUNT_CONFIG.adminPassword())
                .clickContactLink()
                .clickCreateContactButton()
                .setLastNameInput(lastName)
                .clickSaveButton()
                .checkLastName(lastName);
    }
}
