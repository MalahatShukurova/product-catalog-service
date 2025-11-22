package orient.academy.productcatalogservice.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import orient.academy.productcatalogservice.catalog.model.Product;
import orient.academy.productcatalogservice.config.AppProperties;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final AppProperties appProperties;

    List<Product> products = new ArrayList<>();

    @PostConstruct
    public void initProducts() {

        log.info("Initializing products...");

        Product product1 = Product.builder()
                .id(1L)
                .category("Laptop")
                .name("Laptop")
                .description("Laptop")
                .price(999.99)
                .inStock(true)
                .build();

        Product product2 = Product.builder()
                .id(2L)
                .category("Mouse")
                .name("Mouse")
                .description("Mouse")
                .price(29.99)
                .inStock(true)
                .build();

        Product product3 = Product.builder()
                .id(3L)
                .category("Monitor")
                .name("Monitor")
                .description("Monitor")
                .price(299.99)
                .inStock(false)
                .build();

        products.add(product1);
        products.add(product2);
        products.add(product3);

        log.info("Initialized {} products.", products.size());
    }

    public Product addProduct(Product product) {
        log.info("Adding product: {}", product.getName());
        products.add(product);
        return product;
    }



}
