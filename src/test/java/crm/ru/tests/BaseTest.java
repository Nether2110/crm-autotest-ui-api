package crm.ru.tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import configs.driver.DriverConfiguration;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseTest {

    @BeforeAll
    public static void setup() {
        DriverConfiguration.setup();
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true)
                .savePageSource(true)
                .includeSelenideSteps(true));
    }


    @AfterAll
    public static void close() {
        DriverConfiguration.close();
    }
}
