package crm.ru.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class AccountSettingPage extends BasePage {

    private final SelenideElement openDropDownMenu = $("button.dropdown-toggle.dropdown-item-list-button").as("Три точки рядом с эдитом");
    private final SelenideElement printButton = $("[data-name='printPdf']");


    @Step("Нажать на 3 точки")
    public AccountSettingPage clickDropDownMenu() {
        openDropDownMenu.shouldBe(Condition.visible).click();
        return this;
    }

    @Step("Нажать 'Print to PDF'")
    public SelectTemplatePage clickPrintButton() {
        printButton.shouldBe(Condition.visible).click();
        return new SelectTemplatePage();
    }
}
