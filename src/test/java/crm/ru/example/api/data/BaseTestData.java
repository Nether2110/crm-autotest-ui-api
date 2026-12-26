package crm.ru.example.api.data;

import net.datafaker.Faker;

import java.util.UUID;

public abstract class BaseTestData {

    private static final Faker FAKER = new Faker();

    public static String getRandomLastName() {
        return FAKER.name().lastName();
    }

    public static String getRandomProductName() {
        return FAKER.commerce().productName();
    }

    public static Float getRandomPrice() {
        return (float) FAKER.number().randomDouble(2, 10, 1000);
    }

    public static String getRandomDescription() {
        return FAKER.lorem().sentence();
    }

    public static String getRandomImage() {
        return "https://example.com/" + UUID.randomUUID() + ".png";
    }

    public static String getRandomCategory() {
        return FAKER.commerce().department();
    }
}