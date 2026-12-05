package crm.ru.ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Selenide.$;

public class ContactSettingPage extends BasePage {

    private final SelenideElement contactName = $("div.field[data-name='name']");

    @Step("Имя созданного контакта равно - [{0}]")
    public void checkLastName(String expectedLastname) {
        Assertions.assertEquals(expectedLastname, getText(contactName), "User Name не равен ожидаемому");
    }
}
