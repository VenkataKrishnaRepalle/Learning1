## Solid Principles using Java
The SOLID principles are a set of five design principles that help developers create maintainable and scalable software. They were introduced by Robert C. Martin and are widely used in object-oriented programming. Here’s a brief overview of each principle along with Java code examples.
### 1. Single Responsibility Principle (SRP)
A class should have only one reason to change, meaning it should only have one responsibility.
```java
class Invoice {
    private double amount;
    public Invoice(double amount) {
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
}
class InvoicePrinter {
    public void print(Invoice invoice) {
        System.out.println("Invoice Amount: " + invoice.getAmount());
    }
}
```
### 2. Open/Closed Principle (OCP)
Software entities (classes, modules, functions, etc.) should be open for extension but closed for modification.
```java
abstract class Shape {
    abstract double area();
}
class Circle extends Shape {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}
class Rectangle extends Shape {
    private double width, height;
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    @Override
    double area() {
        return width * height;
    }
}
```
### 3. Liskov Substitution Principle (LSP)
Objects of a superclass should be replaceable with objects of a subclass without affecting the correctness of the program.
```java
class Bird {
    public void fly() {
        System.out.println("Flying");
    }
}
class Sparrow extends Bird {
}
class Ostrich extends Bird {
    @Override
    public void fly() {
        throw new UnsupportedOperationException("Ostriches can't fly");
    }
}
```
### 4. Interface Segregation Principle (ISP)
Clients should not be forced to depend on interfaces they do not use.
```java
interface Printer {
    void print();
}
interface Scanner {
    void scan();
}
class MultiFunctionPrinter implements Printer, Scanner {
    @Override
    public void print() {
        System.out.println("Printing...");
    }  
    @Override
    public void scan() {
        System.out.println("Scanning...");
    }
}
class SimplePrinter implements Printer {
    @Override
    public void print() {
        System.out.println("Printing...");
    }
}
```
### 5. Dependency Inversion Principle (DIP)
High-level modules should not depend on low-level modules. Both should depend on abstractions. Abstractions should not depend on details. Details should depend on abstractions.
```java
interface MessageService {
    void sendMessage(String message, String receiver);
}
class EmailService implements MessageService {
    @Override
    public void sendMessage(String message, String receiver) {
        System.out.println("Email sent to " + receiver + " with message: " + message);
    }
}
class SMSService implements MessageService {
    @Override
    public void sendMessage(String message, String receiver) {
        System.out.println("SMS sent to " + receiver + " with message: " + message);
    }
}
class Notification {
    private MessageService messageService;
    public Notification(MessageService messageService) {
        this.messageService = messageService;
    }
    public void notifyUser(String message, String receiver) {
        messageService.sendMessage(message, receiver);
    }
}
```
By following these SOLID principles, developers can create software that is easier to maintain, extend, and understand.
