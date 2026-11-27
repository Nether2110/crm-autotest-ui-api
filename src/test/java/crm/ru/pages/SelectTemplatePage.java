package crm.ru.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class SelectTemplatePage extends BasePage {
    private final SelenideElement selectTemplate = $("a.link[title='Account']");

    public void clickSaveButton() {
        selectTemplate.shouldBe(Condition.visible).click(); //todo тут все, фантазия кончилась как нам вернуть файл и тд
    }
}
