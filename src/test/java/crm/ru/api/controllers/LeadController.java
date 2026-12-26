package crm.ru.api.controllers;

import crm.ru.api.models.request.leads.LeadRequest;
import crm.ru.api.spec.Specifications;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class LeadController {

    public static ValidatableResponse createLead(LeadRequest lead) {
        return given()
                .spec(Specifications.auth())
                .body(lead)
                .log().body()
                .when()
                .post("v1/Lead")
                .then();
    }
}