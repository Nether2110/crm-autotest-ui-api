package crm.ru.ui.pages;

import com.codeborne.pdftest.PDF;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.io.File;
import java.io.IOException;

import static com.codeborne.selenide.Selenide.$;

public class SelectTemplatePage extends BasePage {

    private final SelenideElement selectTemplate = $("a.link[title='Account']");

    public PDF downloadPdfFile() throws IOException {
        File file = selectTemplate.shouldBe(Condition.visible).download();
        return new PDF(file);
    }
}
