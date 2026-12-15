
import java.util.*;
import java.util.stream.*;

class Product {
    int id;
    String name;
    double price;
    boolean available;

    Product(int id, String name, double price, boolean available) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.available = available;
    }

    public String toString() {
        return name + " - " + price;
    }
}

public class ShoppingExample {
    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", 50000, true),
            new Product(2, "Mobile", 20000, true),
            new Product(3, "Headphones", 2000, false),
            new Product(4, "Keyboard", 1500, true),
            new Product(5, "Mouse", 800, true)
        );

        // 1. anyMatch()
        boolean any = products.stream()
                .anyMatch(p -> p.price > 40000);

        System.out.println("anyMatch: " + any);


        // 2. allMatch()
        boolean all = products.stream()
                .allMatch(p -> p.price > 500);

        System.out.println("allMatch: " + all);


        // 3. noneMatch()
        boolean none = products.stream()
                .noneMatch(p -> p.price > 100000);

        System.out.println("noneMatch: " + none);


        // 4. findFirst()
        Optional<Product> first = products.stream()
                .filter(p -> p.price > 1000)
                .findFirst();

        System.out.println("findFirst: " + first.orElse(null));


        // 5. findAny()
        Optional<Product> anyProduct = products.stream()
                .filter(p -> p.available)
                .findAny();

        System.out.println("findAny: " + anyProduct.orElse(null));
    }
}
