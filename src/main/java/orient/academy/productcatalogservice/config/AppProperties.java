package orient.academy.productcatalogservice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
@Data
public class AppProperties {

    @Data
    public static class Env {
        private String name;
    }

    @Data
    public static class Api {
        private String key;
    }

    @Data
    public static class Cache {
        private boolean enabled;
        private int ttlMinutes = 60;
    }

}
