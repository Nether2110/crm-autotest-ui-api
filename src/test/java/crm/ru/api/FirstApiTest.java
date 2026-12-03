package crm.ru.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class FirstApiTest {

    @BeforeEach
    public void setup() {
        RestAssured.baseURI = "https://fakestoreapi.com";
    }

    @Test
    public void test() {
        given()
                .get("/users")
                .then()
                .log().body()
                .statusCode(200)
                .body("", Matchers.hasSize(10));
    }

    @Test
    public void test2() {
        int id = 3;
        given()
                .pathParams("userID", id)
                .get("users/{userID}")
                .then()
                .log().body()
                .statusCode(200)
                .body("id", Matchers.equalTo(id))
                .body("address.zipcode", Matchers.matchesPattern("\\d{5}-\\d{4}"));
    }

    @Test
    public void test3() {

        String body = """
                {
                  "username": "john_doe",
                  "email": "john@example.com",
                  "password": "pass123"
                }
                """;
        given()
                .contentType(ContentType.JSON)
                .body(body)
                .post("/users")
                .then()
                .statusCode(201)
                .log().body()
                .body("id", Matchers.notNullValue())
                .body("id", Matchers.not(Matchers.empty()))

        ;
    }
}


