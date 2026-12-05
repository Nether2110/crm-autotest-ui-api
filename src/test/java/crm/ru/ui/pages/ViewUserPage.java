package crm.ru.ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Selenide.$x;

public class ViewUserPage extends BasePage {

    private final SelenideElement userName = $x("//div[@data-name = 'userName' and @class='field']");

    @Step("Получить текст из поля userName")
    public String getUserName() {
        return getText(userName);
    }

    @Step("Сравнить поля userName")
    public ViewUserPage checkUserName(String expectedName) {
        String actualName = getUserName();
        Assertions.assertEquals(expectedName, actualName, "User Name не равен ожидаемому");
        return this;
    }
}