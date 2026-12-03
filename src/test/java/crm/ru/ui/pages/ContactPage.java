package crm.ru.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class ContactPage extends BasePage {

    private final SelenideElement createContactButton = $("a[data-action='create'][href='#Contact/create']");

    @Step("Создать контакт")
    public ContactCreatePage clickCreateContactButton() {
        createContactButton.should(Condition.visible).click();
        return new ContactCreatePage();
    }
}
