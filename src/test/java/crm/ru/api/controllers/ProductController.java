package crm.ru.api.controllers;

import crm.ru.api.spec.Specifications;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class ProductController {

    public static ValidatableResponse getAllProducts() {
        return given()
                .spec(Specifications.baseSpec())
                .get("/products")
                .then();
    }

    public static ValidatableResponse postNewProduct(String body) {
        return given()
                .spec(Specifications.baseSpec())
                .body(body)
                .post("/products")
                .then();
    }

    public static ValidatableResponse getSingleProduct(int id) {
        return given()
                .spec(Specifications.baseSpec())
                .pathParam("id", id)
                .get("/products/{id}")
                .then();
    }

    public static ValidatableResponse putUpdateProduct(String body, int id) {
        return given()
                .spec(Specifications.baseSpec())
                .pathParam("id", id)
                .body(body)
                .put("/products/{id}")
                .then();
    }

    public static ValidatableResponse deleteProduct(int id) {
        return given()
                .spec(Specifications.baseSpec())
                .pathParam("id", id)
                .delete("/products/{id}")
                .then();
    }
}
