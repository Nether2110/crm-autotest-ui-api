package crm.ru.ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class LeadPage extends BasePage {
    private final SelenideElement nameField =
            $("[class~='cell'][data-name='name'] .field");

    @Step("Получить имя лида")
    public String getLeadName() {
        return getText(nameField);
    }
}
