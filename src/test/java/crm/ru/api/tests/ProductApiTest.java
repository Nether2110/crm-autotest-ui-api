package crm.ru.api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class ProductApiTest {
    @BeforeEach
    public void setup() {
        RestAssured.baseURI = "https://fakestoreapi.com";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    public void getAllProducts() {
        given()
                .get("/products")
                .then()
                .statusCode(200)
                .body("", Matchers.not(Matchers.empty()))
                .body("", Matchers.instanceOf(List.class))
                .body("id", Matchers.everyItem(notNullValue()))
                .body("title", Matchers.everyItem(notNullValue()))
                .body("price", Matchers.everyItem(notNullValue()))
                .body("description", Matchers.everyItem(notNullValue()))
                .body("category", Matchers.everyItem(notNullValue()))
                .body("image", Matchers.everyItem(notNullValue()));
    }

    @Test
    public void addNewProduct() {
        String body = """
                {
                    "title": "New Product",
                    "price": 29.99
                }
                """;
        given()
                .contentType(ContentType.JSON)
                .body(body)
                .post("/products")
                .then()
                .statusCode(201)
                .body("id", Matchers.notNullValue())
                .body("title", Matchers.equalTo("New Product"))
                .body("price", Matchers.equalTo(29.99));
        ;
    }

    @Test
    public void getSingleProduct() {
        int id = 1;
        given()
                .pathParam("id", id)
                .get("/products/{id}")
                .then()
                .statusCode(200)
                .body("id", Matchers.equalTo(id))
                .body("title", Matchers.not(Matchers.isEmptyOrNullString()))
                .body("price", Matchers.greaterThan(0f));
    }

    @Test
    public void updateProduct() {
        int id = 7;

        String body = """
                {
                    "title": "sapog",
                    "price": 69.69,
                    "description": "Updated description",
                    "image": "https://example.com/image.png",
                    "category": "botinki"
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .pathParam("id", id)
                .body(body)
                .put("/products/{id}")
                .then()
                .statusCode(200)
                .body("id", Matchers.equalTo(id))
                .body("title", Matchers.equalTo("sapog"))
                .body("price", Matchers.equalTo(69.69f))
                .body("description", Matchers.equalTo("Updated description"))
                .body("image", Matchers.equalTo("https://example.com/image.png"))
                .body("category", Matchers.equalTo("botinki"));
        ;
    }

    @Test
    public void deleteProduct() {
        int id = 7;

        given()
                .pathParam("id", id)
                .delete("/products/{id}")
                .then()
                .statusCode(200);
    }
}
