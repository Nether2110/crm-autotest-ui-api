package crm.ru.api.spec;


import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class Specifications {

    public static RequestSpecification base() {
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setRelaxedHTTPSValidation()
                .addFilter(new AllureRestAssured())
                .build();
    }

    public static RequestSpecification auth() {
        return new RequestSpecBuilder()
                .addRequestSpecification(base())
                .addHeader("X-Skip-Duplicate-Check", "true")
                .addHeader("X-Api-Key", "ddab6873a6e40ed1e0facf0770b6af87")
                .build();


    }
}
