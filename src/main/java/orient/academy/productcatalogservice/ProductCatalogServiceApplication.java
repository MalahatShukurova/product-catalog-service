package orient.academy.productcatalogservice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@Slf4j
public class ProductCatalogServiceApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ProductCatalogServiceApplication.class, args);

        var activeProfiles = context.getEnvironment().getActiveProfiles();
        log.info("Active profiles: {}", (Object) activeProfiles);

        var applicationName = context.getEnvironment().getProperty("spring.application.name");
        log.info("Application Name: {}", applicationName);

        var port = context.getEnvironment().getProperty("server.port", Integer.class, 8080);
        log.info("Server port: {}", port);






    }

}
