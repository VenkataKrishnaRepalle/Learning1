package java.practice.streams;

import java.util.*;

class User {
    private String name;
    private List<Order> orders;

    public User(String name, List<Order> orders) {
        this.name = name;
        this.orders = orders;
    }

    public String getName() {
        return name;
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', orders=" + orders + '}';
    }
}

class Order {
    private String product;
    private double price;

    public Order(String product, double price) {
        this.product = product;
        this.price = price;
    }

    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Order{product='" + product + "', price=" + price + "}";
    }
}

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User("Alice", List.of(new Order("Laptop", 1200.00), new Order("Mouse", 25.00))),
                new User("Charlie", List.of(new Order("Smartphone", 800.00))),
                new User("Bob", List.of(new Order("Tablet", 300.00), new Order("Charger", 20.00)))
        );

        users.stream()
                .map(user -> new User(
                        user.getName(),
                        user.getOrders().stream()
                                .filter(order -> order.getPrice() > 100)
                                .toList()
                )).filter(user -> !user.getOrders().isEmpty())
                .forEach(System.out::println);

        users.stream()
                .flatMap(user -> user.getOrders().stream())
                .filter(order -> order.getPrice() > 100)
                .forEach(System.out::println);

        List<Integer> numbers = new ArrayList<>(List.of(1, 3, 7, 2, 5, 3, 9, 7));
        numbers.stream()
                .sorted((a, b) -> b - a)
                .forEach(num -> System.out.print(num + " "));
        System.out.println();

        //Sort users by name ascending order
        users.stream()
                .sorted((a,b) -> b.getName().compareTo(a.getName()))
                        .toList().forEach(System.out::println);

        //Second largest number
        numbers.stream()
                .sorted((a, b) -> b - a)
                .skip(1)
                .findFirst()
                .ifPresent(num -> System.out.println("Second largest number " + num));

        //Find the shortest String
        List<String> strings = Arrays.asList("apple", "banana", "kiwi", "orange", "pear", "amla");
        String shortestString = strings.stream()
                .min(Comparator.comparingInt(String::length))
                .orElse(null);
        System.out.println("Shortest string: " + shortestString);

        //Find the Largest String
        String largestString = strings.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null);
        System.out.println("Largest string: " + largestString);

        //FInd a strings starting with a
        System.out.print("String starts with character a are : ");
        strings.stream()
                .filter(str -> str.startsWith("a"))
                .sorted()
                .forEach(str -> System.out.print(str + " "));
        System.out.println();

        //Product of all elements
        numbers.stream()
                .reduce((a, b) -> a * b)
                .ifPresent(num -> System.out.print("Product of all elements: " + num));
        System.out.println();
        System.out.print("Array numbers: ");
        int[] numbersArray = {1, 2, 3, 4, 5};
        Arrays.stream(numbersArray)
                .boxed()
                .sorted((a, b) -> Integer.compare(b, a))
                .forEach(num -> System.out.print(num + " "));
    }
}
