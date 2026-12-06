package crm.ru.api.tests;

import crm.ru.api.spec.Specifications;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class ProductApiTest extends BaseApiTest {

    @Test
    @Tag("API")
    @Tag("Regress")
    public void getAllProducts() {
        given()
                .spec(Specifications.baseSpec())
                .get("/products")
                .then()
                .statusCode(200).body("", Matchers.hasSize(20))
                .body("id", Matchers.everyItem(notNullValue()))
                .body("title", Matchers.everyItem(notNullValue()))
                .body("price", Matchers.everyItem(notNullValue()))
                .body("description", Matchers.everyItem(notNullValue()))
                .body("category", Matchers.everyItem(notNullValue()))
                .body("image", Matchers.everyItem(notNullValue()));
    }

    @Test
    @Tag("API")
    @Tag("Regress")
    public void addNewProduct() {
        String body = """
                {
                    "title": "New Product",
                    "price": 29.99
                }
                """;
        given()
                .spec(Specifications.baseSpec())
                .body(body)
                .post("/products")
                .then()
                .statusCode(201)
                .body("id", Matchers.notNullValue())
                .body("title", Matchers.equalTo("New Product"))
                .body("price", Matchers.equalTo(29.99f));
        ;
    }

    @Test
    @Tag("API")
    @Tag("Regress")
    public void getSingleProduct() {
        int id = 1;
        given()
                .spec(Specifications.baseSpec())
                .pathParam("id", id)
                .get("/products/{id}")
                .then()
                .statusCode(200)
                .body("id", Matchers.equalTo(id))
                .body("title", Matchers.not(Matchers.isEmptyOrNullString())).body("price", Matchers.greaterThan(0.0f));
    }

    @Test
    @Tag("API")
    @Tag("Regress")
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
                .spec(Specifications.baseSpec())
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
    @Tag("API")
    @Tag("Regress")
    public void deleteProduct() {
        int id = 7;
        given()
                .spec(Specifications.baseSpec())
                .pathParam("id", id)
                .delete("/products/{id}")
                .then()
                .statusCode(200);
    }
}
