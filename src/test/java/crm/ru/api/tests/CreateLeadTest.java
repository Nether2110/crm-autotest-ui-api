package crm.ru.api.tests;

import com.codeborne.selenide.Selenide;
import crm.ru.api.controllers.LeadController;
import crm.ru.api.data.leads.LeadDataGenerator;
import crm.ru.api.models.request.leads.LeadRequest;
import crm.ru.configs.ConfigsProvider;
import crm.ru.ui.pages.LeadPage;
import crm.ru.ui.pages.LoginPage;
import crm.ru.ui.tests.BaseUiTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class CreateLeadTest extends BaseUiTest {

    @BeforeEach
    public void setupApi() {
        RestAssured.baseURI = ConfigsProvider.TEST_CONFIG.baseUrlApi();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    public void createLeadTest() {

        LeadRequest lead = LeadDataGenerator.generateLead();

        Response response = LeadController.createLead(lead)
                .statusCode(200)
                .extract()
                .response();

        String leadId = response.jsonPath().getString("id");

        new LoginPage()
                .logIn(
                        ConfigsProvider.ACCOUNT_CONFIG.adminLogin(),
                        ConfigsProvider.ACCOUNT_CONFIG.adminPassword()
                );

        Selenide.open("http://localhost:8080/#Lead/view/" + leadId);

        String actualName = new LeadPage().getLeadName();

        Assertions.assertEquals(
                "Mr. " + lead.getName(),
                actualName
        );
    }
}
