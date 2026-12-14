package menu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class MenuServiceApp {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(MenuServiceApp.class);
        app.setDefaultProperties(Map.of("server.port", "8081"));
        app.run(args);
    }
}
