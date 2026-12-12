package crm.ru.data.product;


import crm.ru.api.models.Product;
import crm.ru.data.BaseTestData;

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
