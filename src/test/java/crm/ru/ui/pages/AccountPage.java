package crm.ru.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class AccountPage extends BasePage {
    private final SelenideElement accountNameButton = $("a.link[href*='Account/view']");

    public AccountSettingPage clickAccountNameButton() {
        accountNameButton.shouldBe(Condition.visible).click();
        return new AccountSettingPage();
    }
}
