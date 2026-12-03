package crm.ru.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage extends BasePage {

    private final SelenideElement openHeaderDropDown = $("#nav-menu-dropdown").as("Три точки в хедере");
    private final SelenideElement userViewButton = $x("//uL[@role='menu']//a[contains(@href,'User/view')]");
    private final SelenideElement logOutButton = $x("//ul[@role='menu']//a[@data-name='logout']");
    private final SelenideElement contactLink = $("li[data-name='Contact'] a").as("Перейти в раздел контакты");
    private final SelenideElement accountLink = $("a.nav-link[href='#Account']").as("Перейти в раздел аккаунты");


    public MainPage() {
        $("a.notifications-button").should(Condition.visible.because("Главная страница не открылась"));
    }

    @Step("Нажать '3 точки'")
    public MainPage clickOpenHeaderDropDown() {
        openHeaderDropDown.click();
        return this;
    }

    @Step("Нажать кнопку 'UserView'")
    public ViewUserPage clickUserView() {
        userViewButton.should(Condition.and("Поле доступно", Condition.visible, Condition.enabled)).click();
        return new ViewUserPage();
    }

    @Step("Нажать кнопку 'Accounts'")
    public AccountPage clickAccountButton() {
        accountLink.shouldBe(Condition.visible).click();
        return new AccountPage();
    }

    @Step("Нажать на кнопку 'LogOut")
    public LoginPage clickLogOutButton() {
        logOutButton.should(Condition.visible).click();
        return new LoginPage();
    }

    @Step("Выбрать в боковом меню раздел 'Contacts'")
    public ContactPage clickContactLink() {
        contactLink.click();
        return new ContactPage();
    }
}
