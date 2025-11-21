package orient.academy.productcatalogservice.catalog.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    Long id;
    String name;
    String description;
    Double price;
    Boolean inStock;
    String category;
}
