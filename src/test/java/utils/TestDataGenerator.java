package utils;

import crm.ru.api.models.Product;


public class TestDataGenerator {
    public static Product generateProduct() {

        Product product = new Product();

        product.setTitle(RandomUtils.getRandomProductName());
        product.setPrice(RandomUtils.getRandomPrice());
        product.setDescription(RandomUtils.getRandomDescription());
        product.setImage(RandomUtils.getRandomImage());
        product.setCategory(RandomUtils.getRandomCategory());

        return product;
    }
}
