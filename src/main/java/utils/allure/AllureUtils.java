package utils.allure;


import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Attachment;
import org.openqa.selenium.*;

import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class AllureUtils {

    private static WebDriver getDriver() {
        return WebDriverRunner.getWebDriver();
    }

    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] attachScreenshot() {
        return ((TakesScreenshot) getDriver())
                .getScreenshotAs(OutputType.BYTES);
    }

    @Attachment(value = "Page Source", type = "text/html")
    public static byte[] attachPageSource() {
        return getDriver()
                .getPageSource()
                .getBytes(StandardCharsets.UTF_8);
    }

    @Attachment(value = "Cookies", type = "text/plain")
    public static String attachCookies() {

        Set<Cookie> cookies = getDriver()
                .manage()
                .getCookies();

        Pattern sensitivePattern = Pattern.compile(
                "(?i).*(token|auth|secret|password|session|jwt|key|credential).*"
        );

        return cookies.stream()
                .map(cookie -> {
                    String value = sensitivePattern
                            .matcher(cookie.getName())
                            .matches()
                            ? "***MASKED***"
                            : cookie.getValue();

                    return String.format(
                            "Name: %s%nValue: %s%nDomain: %s%nPath: %s%n",
                            cookie.getName(),
                            value,
                            cookie.getDomain(),
                            cookie.getPath()
                    );
                })
                .collect(Collectors.joining("\n"));
    }

    @Attachment(value = "Local Storage", type = "application/json")
    public static String attachLocalStorage() {
        return (String) ((JavascriptExecutor) getDriver())
                .executeScript(
                        "return JSON.stringify(window.localStorage, null, 2);"
                );
    }

    public static void attachAll() {
        attachScreenshot();
        attachPageSource();
        attachCookies();
        attachLocalStorage();
    }
}
