package work021;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:work021/application.properties")
public class Work021Application {
    public static void main(String[] args) {
        SpringApplication.run(Work021Application.class, args);
    }
}