package crm.ru.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class ContactSettingPage extends BasePage {

    private final SelenideElement contactName = $("div.field[data-name='name']");

    @Step("Получить имя контакта")
    public String getContactName() {
        return getText(contactName);
    }
}
