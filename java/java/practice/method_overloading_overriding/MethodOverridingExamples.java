package java.practice.method_overloading_overriding; /**
 * Comprehensive examples demonstrating Method Overriding in Java
 * This file contains various scenarios of method overriding
 */

// ================ BASIC INHERITANCE AND OVERRIDING ================

/**
 * Base Animal class
 */
class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to be overridden
    public void makeSound() {
        System.out.println(name + " makes a generic animal sound");
    }

    // Method to be overridden
    public void move() {
        System.out.println(name + " moves around");
    }

    // Method that won't be overridden
    public void sleep() {
        System.out.println(name + " is sleeping peacefully");
    }

    // Method to be overridden with different behavior
    public void eat() {
        System.out.println(name + " is eating food");
    }

    public void displayInfo() {
        System.out.println("Animal: " + name + ", Age: " + age);
    }
}

/**
 * Dog class extending Animal
 */
class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " the " + breed + " barks: Woof! Woof!");
    }

    @Override
    public void move() {
        System.out.println(name + " runs on four legs");
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating dog food and treats");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Breed: " + breed);
    }

    // Additional method specific to Dog
    public void wagTail() {
        System.out.println(name + " is wagging its tail happily!");
    }
}

/**
 * Cat class extending Animal
 */
class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }

    @Override
    public void move() {
        System.out.println(name + " moves gracefully and silently");
    }

    @Override
    public void sleep() {
        System.out.println(name + " sleeps for 16 hours a day in a cozy spot");
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating cat food delicately");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Indoor cat: " + isIndoor);
    }

    // Additional method specific to Cat
    public void purr() {
        System.out.println(name + " is purring contentedly");
    }
}

/**
 * Bird class extending Animal
 */
class Bird extends Animal {
    private double wingspan;

    public Bird(String name, int age, double wingspan) {
        super(name, age);
        this.wingspan = wingspan;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " chirps: Tweet! Tweet!");
    }

    @Override
    public void move() {
        System.out.println(name + " flies through the air with wingspan of " + wingspan + " cm");
    }

    @Override
    public void eat() {
        System.out.println(name + " is pecking at seeds and insects");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Wingspan: " + wingspan + " cm");
    }
}

// ================ ABSTRACT CLASS OVERRIDING ================

/**
 * Abstract Shape class
 */
abstract class Shape {
    protected String color;
    protected double x, y; // position

    public Shape(String color, double x, double y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    // Abstract method - must be overridden
    public abstract double calculateArea();

    // Abstract method - must be overridden
    public abstract double calculatePerimeter();

    // Concrete method - can be overridden
    public void displayInfo() {
        System.out.println("Shape: " + this.getClass().getSimpleName() +
                ", Color: " + color + ", Position: (" + x + ", " + y + ")");
    }

    // Concrete method - can be overridden
    public void move(double newX, double newY) {
        this.x = newX;
        this.y = newY;
        System.out.println("Shape moved to (" + x + ", " + y + ")");
    }
}

/**
 * Rectangle class extending Shape
 */
class Rectangle extends Shape {
    private double width, height;

    public Rectangle(String color, double x, double y, double width, double height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Dimensions: " + width + " x " + height);
        System.out.println("Area: " + calculateArea() + ", Perimeter: " + calculatePerimeter());
    }
}

/**
 * Circle class extending Shape
 */
class Circle extends Shape {
    private double radius;

    public Circle(String color, double x, double y, double radius) {
        super(color, x, y);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Radius: " + radius);
        System.out.printf("Area: %.2f, Perimeter: %.2f%n", calculateArea(), calculatePerimeter());
    }

    @Override
    public void move(double newX, double newY) {
        super.move(newX, newY);
        System.out.println("Circle with radius " + radius + " has been moved");
    }
}

// ================ INTERFACE OVERRIDING ================

/**
 * Drawable interface
 */
interface Drawable {
    void draw();

    // Default method (Java 8+)
    default void display() {
        System.out.println("Displaying a drawable object");
    }

    // Static method (Java 8+)
    static void showDrawingInstructions() {
        System.out.println("To draw: implement the draw() method");
    }
}

/**
 * Colorable interface
 */
interface Colorable {
    void setColor(String color);

    String getColor();
}

/**
 * DrawableShape implementing interfaces
 */
class DrawableShape implements Drawable, Colorable {
    private String color;
    private String shapeType;

    public DrawableShape(String shapeType, String color) {
        this.shapeType = shapeType;
        this.color = color;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " " + shapeType);
    }

    @Override
    public void display() {
        System.out.println("Displaying a beautiful " + color + " " + shapeType);
    }

    @Override
    public void setColor(String color) {
        this.color = color;
        System.out.println("Color changed to " + color);
    }

    @Override
    public String getColor() {
        return color;
    }
}

// ================ ADVANCED OVERRIDING CONCEPTS ================

/**
 * Vehicle class with covariant return types
 */
class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    // Method returning Vehicle
    public Vehicle clone() {
        return new Vehicle(this.brand);
    }

    public void start() {
        System.out.println(brand + " vehicle is starting...");
    }

    public void displayInfo() {
        System.out.println("Vehicle: " + brand);
    }
}

/**
 * Car class with covariant return type
 */
class Car extends Vehicle {
    private int doors;

    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }

    // Covariant return type - returns Car instead of Vehicle
    @Override
    public Car clone() {
        return new Car(this.brand, this.doors);
    }

    @Override
    public void start() {
        super.start();
        System.out.println("Car engine is running with " + doors + " doors");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors);
    }
}

// ================ DEMONSTRATION CLASS ================

/**
 * Main class to demonstrate method overriding
 */
public class MethodOverridingExamples {

    public static void main(String[] args) {
        System.out.println("=== METHOD OVERRIDING DEMONSTRATIONS ===\n");

        // 1. Basic inheritance and overriding
        System.out.println("1. Basic inheritance and overriding:");
        Animal[] animals = {
                new Dog("Buddy", 3, "Golden Retriever"),
                new Cat("Whiskers", 2, true),
                new Bird("Tweety", 1, 15.5)
        };

        for (Animal animal : animals) {
            animal.displayInfo();
            animal.makeSound();
            animal.move();
            animal.eat();
            animal.sleep();
            System.out.println();
        }

        // 2. Polymorphism demonstration
        System.out.println("2. Polymorphism demonstration:");
        Animal myPet = new Dog("Max", 5, "Labrador");
        myPet.makeSound(); // Calls Dog's overridden method
        myPet.move(); // Calls Dog's overridden method

        myPet = new Cat("Fluffy", 3, false);
        myPet.makeSound(); // Calls Cat's overridden method
        myPet.move(); // Calls Cat's overridden method
        System.out.println();

        // 3. Abstract class overriding
        System.out.println("3. Abstract class overriding:");
        Shape[] shapes = {
                new Rectangle("Red", 0, 0, 10, 5),
                new Circle("Blue", 5, 5, 3)
        };

        for (Shape shape : shapes) {
            shape.displayInfo();
            shape.move(10, 10);
            System.out.println();
        }

        // 4. Interface overriding
        System.out.println("4. Interface overriding:");
        DrawableShape drawable = new DrawableShape("Triangle", "Green");
        drawable.draw();
        drawable.display();
        drawable.setColor("Purple");
        System.out.println("Current color: " + drawable.getColor());
        Drawable.showDrawingInstructions();
        System.out.println();

        // 5. Covariant return types
        System.out.println("5. Covariant return types:");
        Vehicle vehicle = new Vehicle("Generic");
        Car car = new Car("Toyota", 4);

        Vehicle clonedVehicle = vehicle.clone();
        Car clonedCar = car.clone(); // Covariant return type

        clonedVehicle.displayInfo();
        clonedCar.displayInfo();
        System.out.println();

        // 6. Method resolution at runtime
        System.out.println("6. Runtime method resolution:");
        Vehicle[] vehicles = {
                new Vehicle("Generic Vehicle"),
                new Car("Honda", 2)
        };

        for (Vehicle v : vehicles) {
            v.start(); // Calls appropriate overridden method
            v.displayInfo();
            System.out.println();
        }

        System.out.println("=== END OF DEMONSTRATIONS ===");
    }
}
