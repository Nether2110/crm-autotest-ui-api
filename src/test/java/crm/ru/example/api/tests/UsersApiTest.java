package crm.ru.example.api.tests;

import crm.ru.example.api.controllers.UserController;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class UsersApiTest extends BaseApiTest {


    @Test
    @Tag("API")
    @Tag("Regress")
    public void test() {
        UserController.getUsers()
                .statusCode(200)
                .body("", Matchers.hasSize(10));
    }

    @Test
    @Tag("API")
    @Tag("Regress")
    public void test2() {
        int id = 3;
        UserController.getUserById(id)
                .statusCode(200)
                .body("id", Matchers.equalTo(id))
                .body("address.zipcode", Matchers.matchesPattern("\\d{5}-\\d{4}"));
    }

    @Test
    @Tag("API")
    @Tag("Regress")
    public void test3() {
        String body = """
                {
                  "username": "john_doe",
                  "email": "john@example.com",
                  "password": "pass123"
                }
                """;
        UserController.postUser(body)
                .statusCode(201)
                .body("id", Matchers.notNullValue())
                .body("id", Matchers.not(Matchers.empty()));
    }
}