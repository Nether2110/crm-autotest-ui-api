package crm.ru.ui.tests;

import configs.ConfigsProvider;
import crm.ru.ui.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import utils.RandomUtils;


public class ContactCreateTest extends BaseUiTest {

    private final String lastName = RandomUtils.getRandomLastName();

    @Test
    @Tag("UI")
    @Tag("Regress")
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
