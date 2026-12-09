package work020;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

import java.util.Properties;

@Configuration
@ComponentScan(basePackages = "work020")
@PropertySource(
        value = "file:src/homework/work020/application.properties",
        encoding = "UTF-8"
)
public class AppConfig {

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        PropertySourcesPlaceholderConfigurer configurer =
                new PropertySourcesPlaceholderConfigurer();

        Properties defaults = new Properties();
        defaults.setProperty("score.group1", "1");
        defaults.setProperty("score.group2", "2");
        defaults.setProperty("score.group3", "3");

        configurer.setProperties(defaults);
        configurer.setIgnoreResourceNotFound(true);
        configurer.setIgnoreUnresolvablePlaceholders(true);

        return configurer;
    }
}
