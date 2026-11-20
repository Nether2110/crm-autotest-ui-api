package crm.ru.tests;

import configs.ConfigsProvider;
import crm.ru.pages.LoginPage;
import io.qameta.allure.Description;
import net.datafaker.Faker;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;



public class ContactCreateTest extends BaseTest {

    private final Faker faker = new Faker();

    String lastName = faker.name().lastName();

    @Test
    @Description("Создание контакта")
    public void ContactCreate() {
        String actualText = new LoginPage()
                .logIn(ConfigsProvider.ACCOUNT_CONFIG.adminLogin(), ConfigsProvider.ACCOUNT_CONFIG.adminLogin())
                .clickContactLink()
                .clickCreateContactButton()
                .setLastNameInput(lastName)
                .clickSaveButton()
                .getContactName();

        Assertions.assertEquals(lastName, actualText, "User Name не равен ожидаемому");
    }
}
