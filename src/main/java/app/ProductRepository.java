package app;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {
    private List<Product> products;

    @PostConstruct
    public void init() {
        products = new ArrayList<>();
        products.add(new Product(1, "Milk", 30.50));
        products.add(new Product(2, "Bread", 15.00));
        products.add(new Product(3, "Cheese", 250.00));
        products.add(new Product(4, "Eggs", 60.00));
        products.add(new Product(5, "Coffee", 180.00));
        System.out.println("--- Repository initialized with " + products.size() + " products ---");
    }

    public List<Product> findAll() {
        return products;
    }

    public Product findById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}