package configs;

import configs.driver.AccountConfig;
import org.aeonbits.owner.ConfigFactory;

public class ConfigsProvider {

    public static final TestConfig TEST_CONFIG = ConfigFactory.create(TestConfig.class);
    public static final AccountConfig ACCOUNT_CONFIG = ConfigFactory.create(AccountConfig.class);
}
