package app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        ProductRepository repository = context.getBean(ProductRepository.class);
        Cart cart = context.getBean(Cart.class);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nAvailable Products:");
            repository.findAll().forEach(System.out::println);

            System.out.println("\nMENU:");
            System.out.println("1. Add product by ID");
            System.out.println("2. Remove product by ID");
            System.out.println("3. Show cart");
            System.out.println("0. Exit");
            System.out.print("Action: ");

            String input = scanner.next();

            if ("0".equals(input)) break;

            switch (input) {
                case "1":
                    System.out.print("Enter ID: ");
                    int addId = scanner.nextInt();
                    cart.addProduct(addId);
                    break;
                case "2":
                    System.out.print("Enter ID: ");
                    int removeId = scanner.nextInt();
                    cart.removeProduct(removeId);
                    break;
                case "3":
                    cart.showCart();
                    break;
                default:
                    System.out.println("Unknown command");
            }
        }
        context.close();
    }
}