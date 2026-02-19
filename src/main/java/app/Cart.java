package app;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope("prototype")
public class Cart {
    private final ProductRepository productRepository;
    private final List<Product> cartItems;

    public Cart(ProductRepository productRepository) {
        this.productRepository = productRepository;
        this.cartItems = new ArrayList<>();
    }

    public void addProduct(int id) {
        Product product = productRepository.findById(id);
        if (product != null) {
            cartItems.add(product);
            System.out.println("Added: " + product.getName());
        } else {
            System.out.println("Product with ID " + id + " not found.");
        }
    }

    public void removeProduct(int id) {
        boolean removed = cartItems.removeIf(p -> p.getId() == id);
        if (removed) {
            System.out.println("Product with ID " + id + " removed.");
        } else {
            System.out.println("Product not in cart.");
        }
    }

    public void showCart() {
        System.out.println("\n Your Cart ");
        if (cartItems.isEmpty()) {
            System.out.println("Empty");
        } else {
            cartItems.forEach(System.out::println);
            double total = cartItems.stream().mapToDouble(Product::getPrice).sum();
            System.out.println("Total: " + total);
        }
    }
}