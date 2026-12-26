package crm.ru.api.tests;

import crm.ru.configs.ConfigsProvider;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseApiTest {

    @BeforeEach
    public void setup() {
        RestAssured.baseURI = ConfigsProvider.TEST_CONFIG.baseUrlApi();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
