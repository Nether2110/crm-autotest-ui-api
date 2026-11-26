package utils;

import net.datafaker.Faker;

public class RandomUtils {
    private static final Faker FAKER = new Faker();

    public static String getRandomLastName() {
        return FAKER.name().lastName();
    }
}
