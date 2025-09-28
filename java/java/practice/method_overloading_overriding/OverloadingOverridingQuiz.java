package java.practice.method_overloading_overriding; /**
 * Quick Reference and Quiz for Method Overloading vs Overriding
 * This file contains a comprehensive comparison and practice examples
 */

// ================ QUICK REFERENCE COMPARISON ================

/**
 * METHOD OVERLOADING vs METHOD OVERRIDING - QUICK REFERENCE
 *
 * +------------------+------------------------+------------------------+
 * | ASPECT | METHOD OVERLOADING | METHOD OVERRIDING |
 * +------------------+------------------------+------------------------+
 * | Definition | Multiple methods with | Child class redefines |
 * | | same name, different | parent class method |
 * | | parameters | |
 * +------------------+------------------------+------------------------+
 * | When Resolved | Compile time | Runtime |
 * | | (Static Polymorphism) | (Dynamic Polymorphism) |
 * +------------------+------------------------+------------------------+
 * | Inheritance | Not required | Required |
 * | | (same class) | (parent-child) |
 * +------------------+------------------------+------------------------+
 * | Method Signature | Must be DIFFERENT | Must be SAME |
 * | | (parameters) | (name + parameters) |
 * +------------------+------------------------+------------------------+
 * | Return Type | Can be different | Must be same or |
 * | | | covariant |
 * +------------------+------------------------+------------------------+
 * | Access Modifier | Can be different | Cannot be more |
 * | | | restrictive |
 * +------------------+------------------------+------------------------+
 * | Performance | Faster | Slightly slower |
 * +------------------+------------------------+------------------------+
 * | Purpose | Convenience, multiple | Specialization, |
 * | | ways to call method | customize behavior |
 * +------------------+------------------------+------------------------+
 * | @Override | Not applicable | Recommended |
 * | Annotation | | |
 * +------------------+------------------------+------------------------+
 * | Examples | Constructor overload, | toString(), equals(), |
 * | | println() variants | draw() in shapes |
 * +------------------+------------------------+------------------------+
 */

// ================ INTERACTIVE QUIZ EXAMPLES ================

class QuizExamples {

    // ============ OVERLOADING QUIZ QUESTIONS ============

    /**
     * QUIZ 1: Which method will be called?
     */
    public void quiz1Method(int x) {
        System.out.println("Method A: int parameter = " + x);
    }

    public void quiz1Method(double x) {
        System.out.println("Method B: double parameter = " + x);
    }

    public void quiz1Method(Integer x) {
        System.out.println("Method C: Integer parameter = " + x);
    }

    /**
     * QUIZ 2: Constructor overloading
     */
    public static class QuizStudent {
        private String name;
        private int grade;
        private boolean isActive;

        // Constructor 1
        public QuizStudent(String name) {
            this.name = name;
            this.grade = 0;
            this.isActive = true;
        }

        // Constructor 2
        public QuizStudent(String name, int grade) {
            this.name = name;
            this.grade = grade;
            this.isActive = true;
        }

        // Constructor 3 - Question: Is this valid overloading?
        public QuizStudent(int grade, String name) {
            this.name = name;
            this.grade = grade;
            this.isActive = false;
        }

        public void displayInfo() {
            System.out.println("Student: " + name + ", Grade: " + grade + ", Active: " + isActive);
        }
    }

    /**
     * QUIZ 3: Varargs overloading
     */
    public void quiz3Method(String... args) {
        System.out.println("Varargs method with " + args.length + " arguments");
    }

    public void quiz3Method(String arg1, String arg2) {
        System.out.println("Two-parameter method: " + arg1 + ", " + arg2);
    }

    // ============ OVERRIDING QUIZ QUESTIONS ============

    /**
     * QUIZ 4: Method overriding hierarchy
     */
    static class QuizAnimal {
        public void makeSound() {
            System.out.println("Animal makes a sound");
        }

        public void move() {
            System.out.println("Animal moves");
        }

        protected void breathe() {
            System.out.println("Animal breathes");
        }

        // Can this be overridden?
        private void digest() {
            System.out.println("Animal digests food");
        }

        // Can this be overridden?
        public final void live() {
            System.out.println("Animal lives");
        }

        // Can this be overridden?
        public static void evolve() {
            System.out.println("Species evolves");
        }
    }

    static class QuizDog extends QuizAnimal {
        @Override
        public void makeSound() {
            System.out.println("Dog barks");
        }

        @Override
        public void move() {
            System.out.println("Dog runs on four legs");
        }

        @Override
        protected void breathe() { // Valid - same or less restrictive
            System.out.println("Dog breathes through nose");
        }

        // Question: Which of these are valid?

        // Option A: Can we override private method?
        // private void digest() { System.out.println("Dog digests"); }

        // Option B: Can we override final method?
        // public void live() { System.out.println("Dog lives"); }

        // Option C: Can we override static method?
        public static void evolve() { // This is method hiding, not overriding
            System.out.println("Dogs evolved from wolves");
        }

        // Option D: Can we change access modifier to more restrictive?
        // private void makeSound() { } // This would be invalid
    }

    /**
     * QUIZ 5: Return type covariance
     */
    static class QuizShape {
        public QuizShape createCopy() {
            return new QuizShape();
        }

        public Number getArea() {
            return 0;
        }
    }

    static class QuizCircle extends QuizShape {
        private double radius = 5.0;

        // Question: Are these valid overrides?

        // Option A: Covariant return type
        @Override
        public QuizCircle createCopy() { // Valid - QuizCircle is subtype of QuizShape
            return new QuizCircle();
        }

        // Option B: Return type with inheritance
        @Override
        public Double getArea() { // Valid - Double is subtype of Number
            return Math.PI * radius * radius;
        }

        // Option C: Would this be valid?
        // public String createCopy() { } // Invalid - String is not subtype of
        // QuizShape
    }

    // ============ QUIZ DEMONSTRATION METHODS ============

    public static void runOverloadingQuiz() {
        System.out.println("=== OVERLOADING QUIZ ===\n");

        QuizExamples quiz = new QuizExamples();

        System.out.println("QUIZ 1: Which method gets called?");
        quiz.quiz1Method(42); // Question: A, B, or C?
        quiz.quiz1Method(42.0); // Question: A, B, or C?
        quiz.quiz1Method(Integer.valueOf(42)); // Question: A, B, or C?
        System.out.println("Answer: A (int), B (double), C (Integer)\n");

        System.out.println("QUIZ 2: Constructor overloading");
        QuizStudent s1 = new QuizStudent("Alice");
        QuizStudent s2 = new QuizStudent("Bob", 85);
        QuizStudent s3 = new QuizStudent(90, "Charlie"); // Different parameter order
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        System.out.println("Answer: All constructors are valid overloads\n");

        System.out.println("QUIZ 3: Varargs vs specific parameters");
        quiz.quiz3Method("Hello", "World"); // Question: Which method?
        quiz.quiz3Method("One", "Two", "Three"); // Question: Which method?
        System.out.println("Answer: Two-parameter method for first, varargs for second\n");
    }

    public static void runOverridingQuiz() {
        System.out.println("=== OVERRIDING QUIZ ===\n");

        System.out.println("QUIZ 4: What can be overridden?");
        QuizDog dog = new QuizDog();
        dog.makeSound(); // Overridden
        dog.move(); // Overridden
        dog.breathe(); // Overridden (protected -> protected is ok)
        dog.live(); // Cannot be overridden (final)
        QuizDog.evolve(); // Static method hiding (not overriding)

        System.out.println("\nAnswers:");
        System.out.println("✓ public methods - CAN be overridden");
        System.out.println("✓ protected methods - CAN be overridden");
        System.out.println("✗ private methods - CANNOT be overridden (not inherited)");
        System.out.println("✗ final methods - CANNOT be overridden");
        System.out.println("✗ static methods - CANNOT be overridden (can be hidden)");
        System.out.println();

        System.out.println("QUIZ 5: Covariant return types");
        QuizCircle circle = new QuizCircle();
        QuizShape shape = circle;

        QuizCircle copy1 = circle.createCopy(); // Returns QuizCircle
        QuizShape copy2 = shape.createCopy(); // Returns QuizCircle (runtime type)

        System.out.println("Original circle and copies created successfully");
        System.out.println("Copy1 type: " + copy1.getClass().getSimpleName());
        System.out.println("Copy2 type: " + copy2.getClass().getSimpleName());

        Double area1 = circle.getArea(); // Returns Double
        Number area2 = shape.getArea(); // Returns Double (runtime type)

        System.out.println("Circle area: " + area1);
        System.out.println("Shape area: " + area2);
        System.out.println("Answer: Covariant return types are valid since Java 5\n");
    }
}

// ================ PRACTICAL SCENARIOS ================

/**
 * Real-world scenarios combining overloading and overriding
 */
class PracticalScenarios {

    /**
     * Scenario 1: Logger with overloaded methods
     */
    static class Logger {
        public void log(String message) {
            System.out.println("[INFO] " + message);
        }

        public void log(String level, String message) {
            System.out.println("[" + level + "] " + message);
        }

        public void log(String level, String message, Exception e) {
            System.out.println("[" + level + "] " + message + " - " + e.getMessage());
        }

        public void log(Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    /**
     * Scenario 2: Enhanced logger with overriding
     */
    static class TimestampLogger extends Logger {
        @Override
        public void log(String message) {
            System.out.println(getCurrentTimestamp() + " [INFO] " + message);
        }

        @Override
        public void log(String level, String message) {
            System.out.println(getCurrentTimestamp() + " [" + level + "] " + message);
        }

        @Override
        public void log(String level, String message, Exception e) {
            System.out.println(getCurrentTimestamp() + " [" + level + "] " + message + " - " + e.getMessage());
        }

        private String getCurrentTimestamp() {
            return "[" + System.currentTimeMillis() + "]";
        }
    }

    /**
     * Scenario 3: Calculator with both concepts
     */
    static class Calculator {
        // Overloaded methods for different operations
        public double calculate(double a, double b, String operation) {
            switch (operation.toLowerCase()) {
                case "add":
                    return a + b;
                case "subtract":
                    return a - b;
                case "multiply":
                    return a * b;
                case "divide":
                    return b != 0 ? a / b : Double.NaN;
                default:
                    return 0;
            }
        }

        public double calculate(double... numbers) {
            double sum = 0;
            for (double num : numbers) {
                sum += num;
            }
            return sum;
        }

        public int calculate(int a, int b, String operation) {
            switch (operation.toLowerCase()) {
                case "add":
                    return a + b;
                case "subtract":
                    return a - b;
                case "multiply":
                    return a * b;
                case "divide":
                    return b != 0 ? a / b : 0;
                default:
                    return 0;
            }
        }

        // Method to be overridden
        public void displayResult(double result) {
            System.out.println("Result: " + result);
        }
    }

    static class ScientificCalculator extends Calculator {
        // Additional overloaded methods
        public double calculate(double base, int exponent) {
            return Math.pow(base, exponent);
        }

        public double calculate(double number, String function) {
            switch (function.toLowerCase()) {
                case "sin":
                    return Math.sin(number);
                case "cos":
                    return Math.cos(number);
                case "tan":
                    return Math.tan(number);
                case "sqrt":
                    return Math.sqrt(number);
                case "log":
                    return Math.log(number);
                default:
                    return number;
            }
        }

        @Override
        public void displayResult(double result) {
            System.out.printf("Scientific Result: %.6f%n", result);
        }
    }

    public static void demonstratePracticalScenarios() {
        System.out.println("=== PRACTICAL SCENARIOS ===\n");

        // Scenario 1: Basic logger with overloading
        System.out.println("1. Logger with overloaded methods:");
        Logger logger = new Logger();
        logger.log("Application started");
        logger.log("DEBUG", "User login attempt");
        logger.log("ERROR", "Database connection failed", new RuntimeException("Connection timeout"));
        logger.log(new IllegalArgumentException("Invalid parameter"));
        System.out.println();

        // Scenario 2: Enhanced logger with overriding
        System.out.println("2. Enhanced logger with overriding:");
        Logger timestampLogger = new TimestampLogger();
        timestampLogger.log("Application started with timestamps");
        timestampLogger.log("DEBUG", "Enhanced logging enabled");
        System.out.println();

        // Scenario 3: Calculator combining both concepts
        System.out.println("3. Calculator with overloading and overriding:");
        Calculator calc = new Calculator();
        ScientificCalculator sciCalc = new ScientificCalculator();

        // Demonstrate overloading
        double result1 = calc.calculate(10.5, 5.2, "add");
        int result2 = calc.calculate(15, 3, "multiply");
        double result3 = calc.calculate(1, 2, 3, 4, 5); // varargs

        calc.displayResult(result1);
        calc.displayResult(result2);
        calc.displayResult(result3);

        // Demonstrate scientific calculator
        double result4 = sciCalc.calculate(2.0, 8); // power function
        double result5 = sciCalc.calculate(Math.PI / 4, "sin"); // trigonometric

        sciCalc.displayResult(result4); // Uses overridden method
        sciCalc.displayResult(result5); // Uses overridden method

        System.out.println();
    }
}

// ================ MAIN CLASS ================

/**
 * Main class to run all quizzes and demonstrations
 */
public class OverloadingOverridingQuiz {

    public static void main(String[] args) {
        System.out.println("===================================================");
        System.out.println("JAVA METHOD OVERLOADING & OVERRIDING QUIZ");
        System.out.println("===================================================\n");

        // Run the quizzes
        QuizExamples.runOverloadingQuiz();
        QuizExamples.runOverridingQuiz();

        // Demonstrate practical scenarios
        PracticalScenarios.demonstratePracticalScenarios();

        // Summary
        System.out.println("=== QUIZ SUMMARY ===");
        System.out.println("✓ Method overloading: Same name, different parameters");
        System.out.println("✓ Method overriding: Same signature, different implementation");
        System.out.println("✓ Overloading resolved at compile time");
        System.out.println("✓ Overriding resolved at runtime");
        System.out.println("✓ Both enable polymorphism in different ways");
        System.out.println("\n=== STUDY TIPS ===");
        System.out.println("1. Always use @Override annotation when overriding");
        System.out.println("2. Be careful with overloading similar parameter types");
        System.out.println("3. Remember access modifier rules for overriding");
        System.out.println("4. Understand the difference between static and dynamic polymorphism");
        System.out.println("5. Practice with real-world examples");

        System.out.println("\n===================================================");
        System.out.println("END OF QUIZ - Great job studying these concepts!");
        System.out.println("===================================================");
    }
}
