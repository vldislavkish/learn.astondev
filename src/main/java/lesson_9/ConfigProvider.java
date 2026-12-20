package lesson_9;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;

public interface ConfigProvider {
    Config config = readConfig();

    static Config readConfig() {
        return ConfigFactory.load("application.conf");
    }

    String URL = readConfig().getString("url");
    Integer TEL_TESTUSER = readConfig().getInt("testUser.tel");
    String URL_HELP_PAY_SECTION
            =  readConfig().getString("urlHelpPaySection");
}
