package crm.ru.tests;

import com.codeborne.pdftest.PDF;
import configs.ConfigsProvider;
import crm.ru.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class DownloadTest extends BaseTest {

    @Test
    @Description("Скачивание pdf.файла")
    public void test() throws IOException {
        new LoginPage()
                .logIn(ConfigsProvider.ACCOUNT_CONFIG.adminLogin(), ConfigsProvider.ACCOUNT_CONFIG.adminLogin());
        $("a.nav-link[href='#Account']").shouldBe(visible).click();
        $("a.link[href*='Account/view']").shouldBe(visible).click();
        $("button.dropdown-toggle.dropdown-item-list-button").shouldBe(visible).click();
        $("[data-name='printPdf']").shouldBe(visible).click();
        File file = $("a.link[title='Account']").shouldBe(visible).download();
        PDF pdf = new PDF(file);
        String text = pdf.text;
        Assertions.assertTrue(text.contains("TestName"));
    }
}
