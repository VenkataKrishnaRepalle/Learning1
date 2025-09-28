# Java Method Overloading and Overriding: Complete Guide

## Table of Contents
1. [Method Overloading](#method-overloading)
2. [Method Overriding](#method-overriding)
3. [Key Differences](#key-differences)
4. [Advanced Concepts](#advanced-concepts)
5. [Best Practices](#best-practices)

---

## Method Overloading

### What is Method Overloading?
Method overloading is a feature that allows a class to have multiple methods with the same name but different parameters. It's a compile-time polymorphism (static polymorphism).

### Rules for Method Overloading:
1. **Method name must be the same**
2. **Parameters must be different** (number, type, or order)
3. **Return type can be same or different** (but return type alone cannot distinguish overloaded methods)
4. **Access modifiers can be different**

### Basic Examples

#### 1. Different Number of Parameters
```java
public class Calculator {
    // Method with 2 parameters
    public int add(int a, int b) {
        return a + b;
    }

    // Overloaded method with 3 parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Overloaded method with 4 parameters
    public int add(int a, int b, int c, int d) {
        return a + b + c + d;
    }
}
```

#### 2. Different Parameter Types
```java
public class MathOperations {
    // Method with int parameters
    public int multiply(int a, int b) {
        System.out.println("Multiplying integers: " + a + " * " + b);
        return a * b;
    }

    // Overloaded method with double parameters
    public double multiply(double a, double b) {
        System.out.println("Multiplying doubles: " + a + " * " + b);
        return a * b;
    }

    // Overloaded method with float parameters
    public float multiply(float a, float b) {
        System.out.println("Multiplying floats: " + a + " * " + b);
        return a * b;
    }
}
```

#### 3. Different Order of Parameters
```java
public class DataProcessor {
    // Method with String first, then int
    public void process(String name, int age) {
        System.out.println("Processing: " + name + ", Age: " + age);
    }

    // Overloaded method with int first, then String
    public void process(int id, String name) {
        System.out.println("Processing ID: " + id + ", Name: " + name);
    }
}
```

---

## Method Overriding

### What is Method Overriding?
Method overriding is a feature that allows a subclass to provide a specific implementation of a method that is already defined in its parent class. It's a runtime polymorphism (dynamic polymorphism).

### Rules for Method Overriding:
1. **Method signature must be exactly the same** (name, parameters, return type)
2. **Inheritance relationship must exist**
3. **Cannot override static, final, or private methods**
4. **Access modifier cannot be more restrictive** than the parent method
5. **Can throw same, subclass, or no exceptions** (not broader exceptions)

### Basic Example
```java
// Parent class
class Animal {
    public void makeSound() {
        System.out.println("The animal makes a sound");
    }

    public void sleep() {
        System.out.println("The animal is sleeping");
    }
}

// Child class
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The dog barks: Woof! Woof!");
    }

    // This method is inherited as-is
    // sleep() method is not overridden
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The cat meows: Meow! Meow!");
    }

    @Override
    public void sleep() {
        System.out.println("The cat sleeps for 16 hours a day");
    }
}
```

---

## Key Differences

| Aspect | Method Overloading | Method Overriding |
|--------|-------------------|-------------------|
| **Purpose** | Multiple methods with same name, different parameters | Redefine parent class method in child class |
| **When resolved** | Compile time (Static Polymorphism) | Runtime (Dynamic Polymorphism) |
| **Inheritance** | Not required (same class) | Required (parent-child relationship) |
| **Method signature** | Must be different | Must be exactly same |
| **Return type** | Can be different | Must be same (or covariant) |
| **Access modifier** | Can be different | Cannot be more restrictive |
| **Performance** | Faster (resolved at compile time) | Slightly slower (resolved at runtime) |

---

## Advanced Concepts

### 1. Constructor Overloading
```java
public class Student {
    private String name;
    private int age;
    private String course;

    // Default constructor
    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.course = "Not assigned";
    }

    // Constructor with name only
    public Student(String name) {
        this.name = name;
        this.age = 0;
        this.course = "Not assigned";
    }

    // Constructor with name and age
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.course = "Not assigned";
    }

    // Constructor with all parameters
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Course: " + course);
    }
}
```

### 2. Varargs Method Overloading
```java
public class VarargsExample {
    // Method with fixed parameters
    public void print(String message) {
        System.out.println("Single message: " + message);
    }

    // Overloaded method with varargs
    public void print(String... messages) {
        System.out.print("Multiple messages: ");
        for (String msg : messages) {
            System.out.print(msg + " ");
        }
        System.out.println();
    }

    // Method with specific parameter + varargs
    public void print(String prefix, String... messages) {
        System.out.print(prefix + ": ");
        for (String msg : messages) {
            System.out.print(msg + " ");
        }
        System.out.println();
    }
}
```

### 3. Method Overriding with super keyword
```java
class Vehicle {
    protected String brand;
    protected int maxSpeed;

    public Vehicle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
    }

    public void start() {
        System.out.println("Vehicle is starting...");
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Max Speed: " + maxSpeed + " km/h");
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, int maxSpeed, int numberOfDoors) {
        super(brand, maxSpeed); // Call parent constructor
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void start() {
        super.start(); // Call parent method
        System.out.println("Car engine is running...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Number of doors: " + numberOfDoors);
    }
}
```

### 4. Covariant Return Types (Java 5+)
```java
class Animal {
    public Animal reproduce() {
        return new Animal();
    }
}

class Dog extends Animal {
    @Override
    public Dog reproduce() { // Covariant return type
        return new Dog();
    }
}
```

### 5. Method Overriding with Generics
```java
class GenericParent<T> {
    public void process(T item) {
        System.out.println("Processing in parent: " + item);
    }
}

class GenericChild extends GenericParent<String> {
    @Override
    public void process(String item) {
        System.out.println("Processing string in child: " + item.toUpperCase());
    }
}
```

### 6. Interface Method Overriding
```java
interface Drawable {
    void draw();

    default void display() {
        System.out.println("Displaying drawable object");
    }
}

class Circle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }

    @Override
    public void display() {
        System.out.println("Displaying a beautiful circle");
    }
}
```

### 7. Abstract Method Overriding
```java
abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    // Abstract method - must be overridden
    public abstract double calculateArea();

    // Concrete method - can be overridden
    public void displayColor() {
        System.out.println("Color: " + color);
    }
}

class Rectangle extends Shape {
    private double length, width;

    public Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public void displayColor() {
        super.displayColor();
        System.out.println("This is a rectangle");
    }
}
```

---

## Best Practices

### Method Overloading Best Practices

1. **Use meaningful parameter names**
```java
// Good
public void createUser(String name, int age) { }
public void createUser(String name, String email) { }

// Avoid
public void createUser(String a, int b) { }
public void createUser(String a, String b) { }
```

2. **Avoid ambiguous overloading**
```java
// Problematic - ambiguous for null values
public void process(String data) { }
public void process(Object data) { }

// Better
public void processString(String data) { }
public void processObject(Object data) { }
```

3. **Use varargs carefully**
```java
// Can cause ambiguity
public void method(String... args) { }
public void method(String arg) { }

// Better to be explicit about the distinction
```

### Method Overriding Best Practices

1. **Always use @Override annotation**
```java
class Child extends Parent {
    @Override // This helps catch errors at compile time
    public void someMethod() {
        // implementation
    }
}
```

2. **Follow Liskov Substitution Principle**
```java
// Parent method contract
class BankAccount {
    public void withdraw(double amount) throws InsufficientFundsException {
        // implementation
    }
}

// Child should honor the contract
class SavingsAccount extends BankAccount {
    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        // Can add additional checks but shouldn't weaken the contract
        if (amount > balance - minimumBalance) {
            throw new InsufficientFundsException();
        }
        // implementation
    }
}
```

3. **Call super methods when appropriate**
```java
class Employee {
    public void calculateSalary() {
        // base salary calculation
    }
}

class Manager extends Employee {
    @Override
    public void calculateSalary() {
        super.calculateSalary(); // Calculate base salary first
        // Add manager-specific calculations
    }
}
```

### Common Pitfalls to Avoid

1. **Overloading with similar parameter types**
```java
// Confusing for developers
public void process(int value) { }
public void process(Integer value) { }
public void process(long value) { }
```

2. **Overriding and changing method behavior drastically**
```java
// Bad - changes expected behavior
class List {
    public void add(Object item) {
        // adds item to list
    }
}

class BadList extends List {
    @Override
    public void add(Object item) {
        // removes item instead of adding - violates contract!
    }
}
```

3. **Forgetting about access modifier rules**
```java
class Parent {
    protected void method() { }
}

class Child extends Parent {
    // Error: Cannot reduce visibility
    // private void method() { }

    // Correct: Can maintain or increase visibility
    public void method() { }
}
```

---

This guide covers method overloading and overriding from basic concepts to advanced usage patterns. Understanding these concepts is crucial for effective object-oriented programming in Java and implementing polymorphism correctly.
