package crm.ru.ui.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage extends BasePage {

    private final SelenideElement usernameInput = $("#field-userName");
    private final SelenideElement passwordInput = $x("//input[@id='field-password']");
    private final SelenideElement loginButton = $x("//button[text()='Log in']");
    private final SelenideElement wrongCredNotification = $("#notification");
    private final SelenideElement emptyUsernameNotification = $x("//div[contains(@class, 'popover-content') and text()='Username can not be empty']\n");

    @Step("Ввести логин")
    public LoginPage setUsernameInput(String usernameValue) {
        usernameInput.setValue(usernameValue);
        return this;
    }

    @Step("Ввести пароль")
    public LoginPage setPasswordInput(String passwordValue) {
        passwordInput.setValue(passwordValue);
        return this;
    }

    @Step("Авторизоваться пользователем с логином - [{0}]")
    public MainPage logIn(String login, String password) {
        return Selenide.open("", LoginPage.class)
                .setUsernameInput(login)
                .setPasswordInput(password)
                .clickLoginButton();
    }

    @Step("Нажать на кнопку логин при верных данных")
    public MainPage clickLoginButton() {
        loginButton.click();
        return new MainPage();
    }

    @Step("Нажать на кнопку логин при неверных данных")
    public LoginPage clickLoginButtonWithWrongCred() {
        loginButton.click();
        return this;
    }

    @Step("Проверить текст нотификейшена 'Wrong username/password'")
    public LoginPage checkWrongCredNotification() {
        String actualText = getText(wrongCredNotification);
        Assertions.assertEquals("Wrong username/password", actualText);
        return this;
    }

    @Step("Ошибка о пустом поле логина")
    public String getErrorTextFromUsernameEmptyNotification() {
        return getText(emptyUsernameNotification);
    }

    @Step("Кнопка 'login' отображается на странице")
    public LoginPage isLoginButtonVisible() {
        Assertions.assertTrue(loginButton.isDisplayed(), "Пользователь должен быть перенаправлен на страницу авторизации");
        return this;
    }

    @Step("Проверка текста ошибки")
    public LoginPage checkUsernameEmptyNotification() {
        String actualText = getErrorTextFromUsernameEmptyNotification();
        Assertions.assertTrue(actualText.contains("Username can not be empty"));
        return this;
    }
}
