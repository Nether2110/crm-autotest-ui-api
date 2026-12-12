package crm.ru.utils.allure;

import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

public class AllureListener implements TestWatcher {

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        if (WebDriverRunner.hasWebDriverStarted()) {
            AllureUtils.attachScreenshot();
            AllureUtils.attachPageSource();
            AllureUtils.attachCookies();
            AllureUtils.attachLocalStorage();
        }
    }
}