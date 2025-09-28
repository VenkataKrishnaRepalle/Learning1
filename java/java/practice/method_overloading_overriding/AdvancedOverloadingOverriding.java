package java.practice.method_overloading_overriding; /**
 * Advanced concepts and edge cases in Method Overloading and Overriding
 * This file demonstrates complex scenarios, best practices, and common pitfalls
 */

// ================ ADVANCED OVERLOADING SCENARIOS ================

/**
 * Demonstrates ambiguous method overloading scenarios
 */
class AmbiguityExamples {

    // Example.java 1: Primitive widening vs boxing
    public void method(long value) {
        System.out.println("long method called with: " + value);
    }

    public void method(Integer value) {
        System.out.println("Integer method called with: " + value);
    }

    // Example.java 2: Varargs ambiguity
    public void process(String... args) {
        System.out.println("Varargs method called with " + args.length + " arguments");
    }

    public void process(String arg1, String arg2) {
        System.out.println("Two-parameter method called with: " + arg1 + ", " + arg2);
    }

    // Example.java 3: Null parameter ambiguity
    public void handle(String str) {
        System.out.println("String method: " + str);
    }

    public void handle(Object obj) {
        System.out.println("Object method: " + obj);
    }

    public void handle(StringBuilder sb) {
        System.out.println("StringBuilder method: " + sb);
    }

    public static void demonstrateAmbiguity() {
        AmbiguityExamples example = new AmbiguityExamples();

        System.out.println("=== AMBIGUITY EXAMPLES ===");

        // int will be widened to long, not boxed to Integer
        example.method(42);

        // This calls the two-parameter method, not varargs
        example.process("Hello", "World");

        // This calls varargs
        example.process("One", "Two", "Three");

        // Null ambiguity - most specific type wins
        example.handle("Explicit string");
        example.handle((String) null); // Explicit cast needed for null

        System.out.println();
    }
}

// ================ GENERIC METHOD OVERLOADING ================

/**
 * Demonstrates generic method overloading
 */
class GenericOverloading {

    // Generic method
    public <T> void process(T item) {
        System.out.println("Generic method: " + item + " (Type: " + item.getClass().getSimpleName() + ")");
    }

    // Specific type method - this will be chosen over generic for String
    public void process(String item) {
        System.out.println("String-specific method: " + item);
    }

    // Another generic method with bounded type
    public <T extends Number> void calculate(T number) {
        System.out.println("Number calculation: " + number.doubleValue());
    }

    // Overloaded with different generic signature
    public <T, U> void combineDifferent(T first, U second) {
        System.out.println("Combining different types: " + first + " and " + second);
    }

    public <T> void combineSame(T first, T second) {
        System.out.println("Combining same types: " + first + " and " + second);
    }

    public static void demonstrateGenericOverloading() {
        GenericOverloading example = new GenericOverloading();

        System.out.println("=== GENERIC OVERLOADING ===");

        example.process("Hello"); // Calls String-specific method
        example.process(42); // Calls generic method
        example.process(new Object()); // Calls generic method

        example.calculate(42);
        example.calculate(3.14);

        example.combineDifferent("Hello", 42); // Different types
        example.combineSame("Hello", "World"); // Same types

        System.out.println();
    }
}

// ================ COMPLEX INHERITANCE HIERARCHIES ================

/**
 * Base interface
 */
interface Processor {
    default void process() {
        System.out.println("Default processing in interface");
    }

    void execute();
}

/**
 * Another interface
 */
interface Validator {
    default void process() {
        System.out.println("Default validation processing");
    }

    boolean validate();
}

/**
 * Base class
 */
abstract class BaseProcessor {
    public void process() {
        System.out.println("Base processor processing");
    }

    public abstract void initialize();
}

/**
 * Complex inheritance with multiple interfaces and abstract class
 */
class ComplexProcessor extends BaseProcessor implements Processor, Validator {

    @Override
    public void process() {
        // Need to specify which interface method to call
        System.out.println("ComplexProcessor processing");
        super.process(); // Calls BaseProcessor.process()
        Processor.super.process(); // Calls Processor default method
        Validator.super.process(); // Calls Validator default method
    }

    @Override
    public void execute() {
        System.out.println("Executing complex processing");
    }

    @Override
    public boolean validate() {
        System.out.println("Validating input");
        return true;
    }

    @Override
    public void initialize() {
        System.out.println("Initializing complex processor");
    }
}

// ================ OVERRIDING WITH EXCEPTIONS ================

/**
 * Exception handling in method overriding
 */
class FileProcessor {

    public void readFile(String filename) throws Exception {
        System.out.println("Reading file: " + filename);
        if (filename == null) {
            throw new Exception("Filename cannot be null");
        }
    }

    public void processData() {
        System.out.println("Processing data in base class");
    }
}

class SafeFileProcessor extends FileProcessor {

    // Can throw same, subclass, or no exceptions
    @Override
    public void readFile(String filename) throws RuntimeException {
        System.out.println("Safely reading file: " + filename);
        if (filename == null) {
            throw new RuntimeException("Filename cannot be null");
        }
    }

    // Can override without throwing exceptions
    @Override
    public void processData() {
        try {
            super.processData();
            System.out.println("Additional safe processing");
        } catch (Exception e) {
            System.out.println("Handled exception: " + e.getMessage());
        }
    }
}

// ================ SYNCHRONIZED METHOD OVERRIDING ================

/**
 * Thread-safe method overriding examples
 */
class ThreadSafeBase {
    private int counter = 0;

    public synchronized void increment() {
        counter++;
        System.out.println("Base increment: " + counter);
    }

    public void display() {
        System.out.println("Base display: " + counter);
    }
}

class ThreadSafeChild extends ThreadSafeBase {

    @Override
    public synchronized void increment() {
        super.increment();
        System.out.println("Child additional increment operations");
    }

    @Override
    public synchronized void display() {
        super.display();
        System.out.println("Child synchronized display");
    }
}

// ================ PERFORMANCE CONSIDERATIONS ================

/**
 * Performance comparison between overloading and overriding
 */
class PerformanceExample {

    // Overloaded methods (resolved at compile time)
    public long calculate(int a, int b) {
        return (long) a + b;
    }

    public double calculate(double a, double b) {
        return a + b;
    }

    public String calculate(String a, String b) {
        return a + b;
    }

    // Method that will be overridden
    public void performOperation() {
        System.out.println("Base operation");
    }
}

class OptimizedPerformance extends PerformanceExample {

    @Override
    public void performOperation() {
        System.out.println("Optimized operation");
    }
}

// ================ COMMON PITFALLS AND SOLUTIONS ================

/**
 * Common mistakes and how to avoid them
 */
class CommonPitfalls {

    // Pitfall 1: Overloading with similar types
    public void confusingMethod(int value) {
        System.out.println("int method: " + value);
    }

    public void confusingMethod(Integer value) {
        System.out.println("Integer method: " + value);
    }

    public void confusingMethod(long value) {
        System.out.println("long method: " + value);
    }

    // Better approach: Use descriptive method names
    public void processInt(int value) {
        System.out.println("Processing int: " + value);
    }

    public void processInteger(Integer value) {
        System.out.println("Processing Integer: " + value);
    }

    public void processLong(long value) {
        System.out.println("Processing long: " + value);
    }
}

/**
 * Pitfall: Breaking Liskov Substitution Principle
 */
class BadOverridingExample {

    static class Rectangle {
        protected int width, height;

        public void setWidth(int width) {
            this.width = width;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        public int getArea() {
            return width * height;
        }
    }

    // This violates LSP
    static class Square extends Rectangle {
        @Override
        public void setWidth(int width) {
            this.width = width;
            this.height = width; // Changes both dimensions
        }

        @Override
        public void setHeight(int height) {
            this.width = height; // Changes both dimensions
            this.height = height;
        }
    }

    public static void demonstrateLSPViolation() {
        System.out.println("=== LSP VIOLATION EXAMPLE ===");

        Rectangle rect = new Square();
        rect.setWidth(5);
        rect.setHeight(4);
        // Expected: 20, but might not be if Square changes both dimensions
        System.out.println("Area: " + rect.getArea());

        System.out.println();
    }
}

// ================ BEST PRACTICES EXAMPLES ================

/**
 * Best practices for method overloading and overriding
 */
class BestPracticesExample {

    // Good overloading: Clear distinction
    public void saveUser(String username) {
        System.out.println("Saving user with username: " + username);
    }

    public void saveUser(String username, String email) {
        System.out.println("Saving user with username: " + username + " and email: " + email);
    }

    public void saveUser(User user) {
        System.out.println("Saving user object: " + user);
    }

    // Helper class
    static class User {
        private String username, email;

        public User(String username, String email) {
            this.username = username;
            this.email = email;
        }

        @Override
        public String toString() {
            return "User{username='" + username + "', email='" + email + "'}";
        }
    }
}

/**
 * Template Method Pattern using overriding
 */
abstract class DataProcessor {

    // Template method (final to prevent overriding)
    public final void processData() {
        loadData();
        validateData();
        transformData();
        saveData();
        cleanup();
    }

    protected abstract void loadData();

    protected abstract void validateData();

    protected abstract void transformData();

    protected abstract void saveData();

    // Hook method (can be overridden)
    protected void cleanup() {
        System.out.println("Default cleanup");
    }
}

class XMLDataProcessor extends DataProcessor {

    @Override
    protected void loadData() {
        System.out.println("Loading XML data");
    }

    @Override
    protected void validateData() {
        System.out.println("Validating XML schema");
    }

    @Override
    protected void transformData() {
        System.out.println("Transforming XML data");
    }

    @Override
    protected void saveData() {
        System.out.println("Saving processed XML data");
    }

    @Override
    protected void cleanup() {
        super.cleanup();
        System.out.println("XML-specific cleanup");
    }
}

// ================ MAIN DEMONSTRATION CLASS ================

/**
 * Main class to demonstrate advanced concepts
 */
public class AdvancedOverloadingOverriding {

    public static void main(String[] args) {
        System.out.println("=== ADVANCED OVERLOADING AND OVERRIDING CONCEPTS ===\n");

        // 1. Ambiguity examples
        AmbiguityExamples.demonstrateAmbiguity();

        // 2. Generic overloading
        GenericOverloading.demonstrateGenericOverloading();

        // 3. Complex inheritance
        System.out.println("=== COMPLEX INHERITANCE ===");
        ComplexProcessor processor = new ComplexProcessor();
        processor.initialize();
        processor.process();
        processor.execute();
        processor.validate();
        System.out.println();

        // 4. Exception handling
        System.out.println("=== EXCEPTION HANDLING ===");
        SafeFileProcessor safeProcessor = new SafeFileProcessor();
        try {
            safeProcessor.readFile("test.txt");
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
        safeProcessor.processData();
        System.out.println();

        // 5. Thread safety
        System.out.println("=== THREAD SAFETY ===");
        ThreadSafeChild threadSafe = new ThreadSafeChild();
        threadSafe.increment();
        threadSafe.display();
        System.out.println();

        // 6. Performance considerations
        System.out.println("=== PERFORMANCE CONSIDERATIONS ===");
        PerformanceExample perf = new PerformanceExample();
        OptimizedPerformance optimized = new OptimizedPerformance();

        // Overloading - resolved at compile time
        System.out.println("Overloading results:");
        System.out.println(perf.calculate(5, 3));
        System.out.println(perf.calculate(5.5, 3.2));
        System.out.println(perf.calculate("Hello", "World"));

        // Overriding - resolved at runtime
        System.out.println("Overriding results:");
        PerformanceExample[] objects = { perf, optimized };
        for (PerformanceExample obj : objects) {
            obj.performOperation();
        }
        System.out.println();

        // 7. Common pitfalls
        System.out.println("=== COMMON PITFALLS ===");
        CommonPitfalls pitfalls = new CommonPitfalls();
        pitfalls.confusingMethod(42); // Which method gets called?

        // Better approach
        pitfalls.processInt(42);
        pitfalls.processInteger(Integer.valueOf(42));
        pitfalls.processLong(42L);
        System.out.println();

        // 8. LSP violation
        BadOverridingExample.demonstrateLSPViolation();

        // 9. Template method pattern
        System.out.println("=== TEMPLATE METHOD PATTERN ===");
        DataProcessor xmlProcessor = new XMLDataProcessor();
        xmlProcessor.processData();
        System.out.println();

        // 10. Best practices
        System.out.println("=== BEST PRACTICES ===");
        BestPracticesExample bestPractices = new BestPracticesExample();
        bestPractices.saveUser("john_doe");
        bestPractices.saveUser("jane_doe", "jane@email.com");
        bestPractices.saveUser(new BestPracticesExample.User("bob", "bob@email.com"));

        System.out.println("\n=== END OF ADVANCED DEMONSTRATIONS ===");
    }
}
