package crm.ru.example.api.controllers;

import crm.ru.example.api.models.Product;
import crm.ru.example.api.spec.Specifications;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class ProductController {

    public static ValidatableResponse getAllProducts() {
        return given()
                .spec(Specifications.baseSpec())
                .get("/products")
                .then();
    }

    public static ValidatableResponse postNewProduct(Product product) {
        return given()
                .spec(Specifications.baseSpec())
                .body(product)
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

    public static ValidatableResponse putUpdateProduct(Product product, int id) {
        return given()
                .spec(Specifications.baseSpec())
                .pathParam("id", id)
                .body(product)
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
