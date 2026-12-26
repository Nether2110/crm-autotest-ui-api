package crm.ru.example.api.tests;

import crm.ru.example.api.controllers.ProductController;
import crm.ru.example.api.data.product.ProductDataGenerator;
import crm.ru.example.api.models.Product;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.notNullValue;

public class ProductApiTest extends BaseApiTest {

    @Test
    @Tag("API")
    @Tag("Regress")
    public void getAllProducts() {
        ProductController.getAllProducts()
                .statusCode(200)
                .body("", Matchers.hasSize(20))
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
        Product product = ProductDataGenerator.generateProduct();

        ProductController.postNewProduct(product)
                .statusCode(201)
                .body("id", Matchers.notNullValue())
                .body("title", Matchers.equalTo(product.getTitle()))
                .body("price", Matchers.equalTo(product.getPrice()));
    }

    @Test
    @Tag("API")
    @Tag("Regress")
    public void getSingleProduct() {
        final int id = 1;

        ProductController.getSingleProduct(id)
                .statusCode(200)
                .body("id", Matchers.equalTo(id))
                .body("title", Matchers.not(Matchers.isEmptyOrNullString()))
                .body("price", Matchers.greaterThan(0.0f));
    }

    @Test
    @Tag("API")
    @Tag("Regress")
    public void updateProduct() {
        final int id = 7;

        Product product = ProductDataGenerator.generateProduct();

        ProductController.putUpdateProduct(product, id)
                .statusCode(200)
                .body("id", Matchers.equalTo(id))
                .body("title", Matchers.equalTo(product.getTitle()))
                .body("price", Matchers.equalTo(product.getPrice()))
                .body("description", Matchers.equalTo(product.getDescription()))
                .body("image", Matchers.equalTo(product.getImage()))
                .body("category", Matchers.equalTo(product.getCategory()));
    }

    @Test
    @Tag("API")
    @Tag("Regress")
    public void deleteProduct() {
        final int id = 7;

        ProductController.deleteProduct(id)
                .statusCode(200);
    }
}
