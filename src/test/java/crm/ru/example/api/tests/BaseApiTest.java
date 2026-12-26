package crm.ru.example.api.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseApiTest {

    @BeforeEach
    public void setup() {
        RestAssured.baseURI = "https://fakestoreapi.com";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
