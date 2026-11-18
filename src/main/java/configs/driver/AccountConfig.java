package configs.driver;

import org.aeonbits.owner.Config;

@Config.Sources("classpath:configs/accounts.properties")
public interface AccountConfig extends Config {
    @Key("admin.login")
    String adminLogin();

    @Key("admin.password")
    String adminPassword();
}
