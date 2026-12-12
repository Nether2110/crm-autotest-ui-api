package crm.ru.ui.tests;

import crm.ru.configs.ConfigsProvider;
import crm.ru.data.BaseTestData;
import crm.ru.ui.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;


public class ContactCreateTest extends BaseUiTest {

    private final String lastName = BaseTestData.getRandomLastName();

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
