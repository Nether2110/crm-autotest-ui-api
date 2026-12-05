package crm.ru.ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class ContactCreatePage extends BasePage {

    private final SelenideElement lastNameInput = $("input[data-name='lastName']");
    private final SelenideElement saveButton = $("button[data-action='save']");

    @Step("Заполнить поле lastName -  [{0}]")
    public ContactCreatePage setLastNameInput(String lastNameValue) {
        lastNameInput.setValue(lastNameValue);
        return this;
    }

    @Step("Нажать кнопку 'Save'")
    public ContactSettingPage clickSaveButton() {
        saveButton.click();
        return new ContactSettingPage();
    }
}
