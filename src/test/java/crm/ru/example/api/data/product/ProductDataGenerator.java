package crm.ru.example.api.data.product;


import crm.ru.example.api.data.BaseTestData;
import crm.ru.example.api.models.Product;

public class ProductDataGenerator extends BaseTestData {

    public static Product generateProduct() {
        return Product.builder()
                .description(getRandomDescription())
                .title(getRandomProductName())
                .image(getRandomImage())
                .price(getRandomPrice())
                .category(getRandomCategory())
                .build();
    }
}
