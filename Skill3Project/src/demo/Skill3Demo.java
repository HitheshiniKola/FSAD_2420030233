package demo;
import java.util.*;
import java.util.stream.*;

class Product {
    int id;
    String name;
    int price;
    int quantity;

    Product(int id, String name, int price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return name + " | Price: " + price + " | Qty: " + quantity;
    }
}

public class Skill3Demo {

    public static void main(String[] args) {

        List<Product> list = Arrays.asList(
            new Product(1,"Amazon",3000,10),
            new Product(2,"Flipkart",2000,5),
            new Product(3,"Myntra",4000,8),
            new Product(4,"Ajio",1500,12),
            new Product(5,"Zudio",2500,7),
            new Product(6,"Reliance",3500,3)
        );

        // SORT ASC
        System.out.println("\n=== SORT PRICE ASC ===");
        list.stream()
            .sorted(Comparator.comparingInt(p -> p.price))
            .forEach(System.out::println);

        // SORT DESC
        System.out.println("\n=== SORT PRICE DESC ===");
        list.stream()
            .sorted((a,b) -> b.price - a.price)
            .forEach(System.out::println);

        // PAGINATION
        System.out.println("\n=== FIRST 3 PRODUCTS ===");
        list.stream().limit(3).forEach(System.out::println);

        System.out.println("\n=== NEXT 3 PRODUCTS ===");
        list.stream().skip(3).limit(3).forEach(System.out::println);

        // COUNT
        System.out.println("\nTotal products: " + list.size());

        // COUNT quantity > 0
        long available = list.stream()
                             .filter(p -> p.quantity > 0)
                             .count();
        System.out.println("Products with quantity > 0: " + available);

        // MIN / MAX
        int min = list.stream().mapToInt(p -> p.price).min().getAsInt();
        int max = list.stream().mapToInt(p -> p.price).max().getAsInt();
        System.out.println("\nMin price: " + min);
        System.out.println("Max price: " + max);

        // GROUP BY name
        System.out.println("\n=== GROUP BY NAME ===");
        list.stream()
            .collect(Collectors.groupingBy(p -> p.name, Collectors.counting()))
            .forEach((k,v) -> System.out.println(k + " -> " + v));

        // BETWEEN range
        System.out.println("\n=== PRICE BETWEEN 2000 AND 3500 ===");
        list.stream()
            .filter(p -> p.price >= 2000 && p.price <= 3500)
            .forEach(System.out::println);

        // LIKE starts with A
        System.out.println("\n=== NAME STARTS WITH A ===");
        list.stream()
            .filter(p -> p.name.startsWith("A"))
            .forEach(System.out::println);

        // contains substring
        System.out.println("\n=== NAME CONTAINS 'on' ===");
        list.stream()
            .filter(p -> p.name.contains("on"))
            .forEach(System.out::println);
    }
}

