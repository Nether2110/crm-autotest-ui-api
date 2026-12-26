package crm.ru.ui.tests;

import com.codeborne.pdftest.PDF;
import crm.ru.configs.ConfigsProvider;
import crm.ru.ui.pages.LoginPage;
import io.qameta.allure.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class DownloadTest extends BaseUiTest {

    @Test
    @Tag("UI")
    @Tag("Regress")
    @Description("Скачивание pdf.файла")
    public void test() throws IOException {
        PDF pdf = new LoginPage()
                .logIn(ConfigsProvider.ACCOUNT_CONFIG.adminLogin(), ConfigsProvider.ACCOUNT_CONFIG.adminPassword())
                .clickAccountButton()
                .clickAccountNameButton()
                .clickDropDownMenu()
                .clickPrintButton()
                .downloadPdfFile();

        Assertions.assertTrue(pdf.text.contains("TestName"));
    }
}
