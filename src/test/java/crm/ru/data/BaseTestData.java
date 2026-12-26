package crm.ru.data;

import net.datafaker.Faker;

public abstract class BaseTestData {

    private static final Faker FAKER = new Faker();

    public static String getRandomLastName() {
        return FAKER.name().lastName();
    }

}
