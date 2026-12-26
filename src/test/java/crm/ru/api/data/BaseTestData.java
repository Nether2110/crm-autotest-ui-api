package crm.ru.api.data;


import net.datafaker.Faker;

import java.util.UUID;

public abstract class BaseTestData {

    private static final Faker FAKER = new Faker();

    public static String getRandomFirstName() {
        return FAKER.name().firstName();
    }

    public static String getRandomLastName() {
        return FAKER.name().lastName();
    }

    public static String getRandomCompanyName() {
        return FAKER.company().name();
    }

    public static String getRandomEmail() {
        return "lead_" + UUID.randomUUID() + "@testmail.com";
    }

    public static String getRandomPhoneNumber() {
        return "+1" + FAKER.number().digits(10);
    }

    public static String getRandomTitle() {
        return FAKER.job().title();
    }

    public static String getRandomWebsite() {
        return FAKER.internet().domainName();
    }

    public static String getRandomDescription() {
        return FAKER.lorem().sentence();
    }

    public static Double getRandomOpportunityAmount() {
        return FAKER.number().randomDouble(2, 100, 100000);
    }
}