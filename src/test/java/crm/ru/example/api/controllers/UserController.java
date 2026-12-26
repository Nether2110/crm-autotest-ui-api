package crm.ru.example.api.controllers;

import crm.ru.example.api.spec.Specifications;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class UserController {

    public static ValidatableResponse getUsers() {
        return given()
                .spec(Specifications.baseSpec())
                .get("/users")
                .then();
    }

    public static ValidatableResponse getUserById(int id) {
        return given()
                .spec(Specifications.baseSpec())
                .pathParams("userID", id)
                .get("users/{userID}")
                .then();
    }

    public static ValidatableResponse postUser(String body) {
        return given()
                .spec(Specifications.baseSpec())
                .body(body)
                .post("/users")
                .then();
    }
}
