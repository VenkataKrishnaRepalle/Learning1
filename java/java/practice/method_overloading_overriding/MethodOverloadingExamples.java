package java.practice.method_overloading_overriding;

/**
 * Comprehensive examples demonstrating Method Overloading in Java
 * This file contains various scenarios of method overloading
 */
public class MethodOverloadingExamples {

    // ================ BASIC OVERLOADING EXAMPLES ================

    /**
     * Example.java 1: Different number of parameters
     */
    public int add(int a, int b) {
        System.out.println("Adding two integers: " + a + " + " + b);
        return a + b;
    }

    public int add(int a, int b, int c) {
        System.out.println("Adding three integers: " + a + " + " + b + " + " + c);
        return a + b + c;
    }

    public int add(int a, int b, int c, int d) {
        System.out.println("Adding four integers: " + a + " + " + b + " + " + c + " + " + d);
        return a + b + c + d;
    }

    /**
     * Example.java 2: Different parameter types
     */
    public double add(double a, double b) {
        System.out.println("Adding two doubles: " + a + " + " + b);
        return a + b;
    }

    public String add(String a, String b) {
        System.out.println("Concatenating strings: " + a + " + " + b);
        return a + b;
    }

    /**
     * Example.java 3: Different order of parameters
     */
    public void displayInfo(String name, int age) {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public void displayInfo(int age, String name) {
        System.out.println("Age: " + age + ", Name: " + name);
    }

    public void displayInfo(String name, double salary) {
        System.out.println("Name: " + name + ", Salary: $" + salary);
    }

    // ================ ADVANCED OVERLOADING EXAMPLES ================

    /**
     * Example.java 4: Overloading with arrays
     */
    public int sum(int[] numbers) {
        int total = 0;
        System.out.print("Summing array: [");
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i];
            System.out.print(numbers[i] + (i < numbers.length - 1 ? ", " : ""));
        }
        System.out.println("] = " + total);
        return total;
    }

    public double sum(double[] numbers) {
        double total = 0.0;
        System.out.print("Summing double array: [");
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i];
            System.out.print(numbers[i] + (i < numbers.length - 1 ? ", " : ""));
        }
        System.out.println("] = " + total);
        return total;
    }

    /**
     * Example.java 5: Overloading with varargs
     */
    public void print(String message) {
        System.out.println("Single message: " + message);
    }

    public void printMultiple(String... messages) {
        System.out.print("Multiple messages: ");
        for (String message : messages) {
            System.out.print(message + " ");
        }
        System.out.println();
    }

    public void printWithPrefix(String prefix, String... messages) {
        System.out.print(prefix + ": ");
        for (String message : messages) {
            System.out.print(message + " ");
        }
        System.out.println();
    }

    /**
     * Example.java 6: Constructor overloading
     */
    public static class Person {
        private String name;
        private int age;
        private String email;
        private String phone;

        // Default constructor
        public Person() {
            this.name = "Unknown";
            this.age = 0;
            this.email = "Not provided";
            this.phone = "Not provided";
        }

        // Constructor with name only
        public Person(String name) {
            this.name = name;
            this.age = 0;
            this.email = "Not provided";
            this.phone = "Not provided";
        }

        // Constructor with name and age
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
            this.email = "Not provided";
            this.phone = "Not provided";
        }

        // Constructor with name, age, and email
        public Person(String name, int age, String email) {
            this.name = name;
            this.age = age;
            this.email = email;
            this.phone = "Not provided";
        }

        // Constructor with all parameters
        public Person(String name, int age, String email, String phone) {
            this.name = name;
            this.age = age;
            this.email = email;
            this.phone = phone;
        }

        public void displayInfo() {
            System.out.println("Person Info - Name: " + name + ", Age: " + age +
                    ", Email: " + email + ", Phone: " + phone);
        }
    }

    /**
     * Example.java 7: Method overloading with wrapper classes vs primitives
     */
    public void process(int value) {
        System.out.println("Processing primitive int: " + value);
    }

    public void process(Integer value) {
        System.out.println("Processing Integer wrapper: " + value);
        if (value == null) {
            System.out.println("Value is null!");
        }
    }

    public void process(Object value) {
        System.out.println("Processing Object: " + value);
    }

    /**
     * Example.java 8: Overloading with inheritance hierarchy
     */
    public void handle(Object obj) {
        System.out.println("Handling Object: " + obj.getClass().getSimpleName());
    }

    public void handle(String str) {
        System.out.println("Handling String: " + str);
    }

    public void handle(Number num) {
        System.out.println("Handling Number: " + num);
    }

    // ================ DEMONSTRATION METHOD ================

    public static void main(String[] args) {
        MethodOverloadingExamples example = new MethodOverloadingExamples();

        System.out.println("=== METHOD OVERLOADING DEMONSTRATIONS ===\n");

        // 1. Different number of parameters
        System.out.println("1. Different number of parameters:");
        example.add(5, 3);
        example.add(5, 3, 2);
        example.add(5, 3, 2, 1);
        System.out.println();

        // 2. Different parameter types
        System.out.println("2. Different parameter types:");
        example.add(5.5, 3.2);
        example.add("Hello", "World");
        System.out.println();

        // 3. Different order of parameters
        System.out.println("3. Different order of parameters:");
        example.displayInfo("John", 25);
        example.displayInfo(30, "Jane");
        example.displayInfo("Alice", 75000.50);
        System.out.println();

        // 4. Array overloading
        System.out.println("4. Array overloading:");
        example.sum(new int[] { 1, 2, 3, 4, 5 });
        example.sum(new double[] { 1.1, 2.2, 3.3, 4.4, 5.5 });
        System.out.println();

        // 5. Varargs overloading
        System.out.println("5. Varargs overloading:");
        example.print("Single message");
        example.printMultiple("First", "Second", "Third");
        example.printWithPrefix("Prefix", "Message1", "Message2", "Message3");
        System.out.println();

        // 6. Constructor overloading
        System.out.println("6. Constructor overloading:");
        Person p1 = new Person();
        Person p2 = new Person("John");
        Person p3 = new Person("Jane", 25);
        Person p4 = new Person("Bob", 30, "bob@email.com");
        Person p5 = new Person("Alice", 28, "alice@email.com", "123-456-7890");

        p1.displayInfo();
        p2.displayInfo();
        p3.displayInfo();
        p4.displayInfo();
        p5.displayInfo();
        System.out.println();

        // 7. Wrapper vs primitive
        System.out.println("7. Wrapper vs primitive:");
        example.process(42); // calls int version
        example.process(Integer.valueOf(42)); // calls Integer version
        example.process((Integer) null); // calls Integer version
        example.process("Hello"); // calls Object version
        System.out.println();

        // 8. Inheritance hierarchy
        System.out.println("8. Inheritance hierarchy:");
        example.handle(new Object());
        example.handle("String value");
        example.handle(Integer.valueOf(42));
        example.handle(3.14);

        System.out.println("\n=== END OF DEMONSTRATIONS ===");
    }
}
