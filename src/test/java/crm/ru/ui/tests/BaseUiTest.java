package crm.ru.ui.tests;

import com.codeborne.selenide.WebDriverRunner;
import configs.driver.DriverConfiguration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import utils.allure.AllureListener;

@ExtendWith({AllureListener.class})
public abstract class BaseUiTest {

    @BeforeAll
    public static void setup() {
        DriverConfiguration.setup();
    }


    @AfterAll
    public static void close() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            DriverConfiguration.close();
        }
    }
}
