# Java 12-17 Features: From Scratch to Advanced

---

## Table of Contents
1. [Introduction to Java 12-17](#introduction-to-java-12-17)
2. [Switch Expressions](#switch-expressions)
3. [Text Blocks](#text-blocks)
4. [Records](#records)
5. [Sealed Classes](#sealed-classes)
6. [Pattern Matching](#pattern-matching)
7. [Other Notable Features (Java 12-17)](#other-notable-features-java-12-17)
8. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Java 12-17
Java 12-17 brought a series of powerful enhancements to the language, focusing on developer productivity, code clarity, and modern programming paradigms. Key features include switch expressions, text blocks, records, sealed classes, and pattern matching, along with many API and JVM improvements.

---

## Switch Expressions
Switch expressions (Java 12 preview, Java 14 standard) allow switch to be used as an expression, returning a value and supporting concise syntax.

**Example:**
```java
int day = 3;
String dayType = switch (day) {
    case 1, 7 -> "Weekend";
    case 2, 3, 4, 5, 6 -> "Weekday";
    default -> throw new IllegalArgumentException("Invalid day");
};
System.out.println(dayType); // Weekday
```

**Yield keyword:**
```java
String result = switch (value) {
    case "A": yield "Alpha";
    case "B": yield "Beta";
    default: yield "Unknown";
};
```

---

## Text Blocks
Text blocks (Java 13 preview, Java 15 standard) simplify multi-line string literals.

**Example:**
```java
String json = """
    {
        "name": "Java",
        "version": 17
    }
    """;
System.out.println(json);
```

---

## Records
Records (Java 14 preview, Java 16 standard) provide a compact syntax for immutable data classes.

**Example:**
```java
public record Person(String name, int age) {}

Person p = new Person("Alice", 30);
System.out.println(p.name()); // Alice
System.out.println(p.age());  // 30
```

---

## Sealed Classes
Sealed classes (Java 15 preview, Java 17 standard) restrict which classes can extend or implement them.

**Example:**
```java
public sealed class Shape permits Circle, Square {}
final class Circle extends Shape {}
final class Square extends Shape {}
```

---

## Pattern Matching
Pattern matching for instanceof (Java 16 standard) and switch (Java 17 preview) simplify type checks and casting.

**Instanceof Example:**
```java
Object obj = "Hello";
if (obj instanceof String s) {
    System.out.println(s.toUpperCase());
}
```

**Pattern Matching for Switch (Java 17 preview):**
```java
static String formatter(Object o) {
    return switch (o) {
        case Integer i -> String.format("int %d", i);
        case Long l    -> String.format("long %d", l);
        case String s  -> String.format("String %s", s);
        default        -> o.toString();
    };
}
```

---

## Other Notable Features (Java 12-17)
- **JEP 189: Shenandoah GC (Java 12, 13, 14, 15, 16, 17):** Low-pause time garbage collector.
- **JEP 346: Promptly Return Unused Committed Memory (Java 12):** Improves memory management.
- **JEP 358: Helpful NullPointerExceptions (Java 14):** Shows which variable was null.
- **JEP 376: ZGC (Java 15, 16, 17):** Production-ready scalable low-latency GC.
- **JEP 409: Sealed Interfaces (Java 17):** Sealed classes for interfaces.
- **JEP 394: Pattern Matching for instanceof (Java 16):** Simplifies type checks.
- **JEP 395: Records (Java 16):** Data classes.
- **JEP 378: Text Blocks (Java 15):** Multi-line strings.
- **JEP 354: Switch Expressions (Java 14):** Switch as an expression.

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is a switch expression in Java?
**Answer:** A switch expression allows switch to return a value, supports concise syntax, and can use the yield keyword.

### 2. How do text blocks improve string handling?
**Answer:** Text blocks allow multi-line string literals, improving readability and reducing the need for escape sequences.

### 3. What are records in Java?
**Answer:** Records are immutable data classes with compact syntax, automatically providing equals, hashCode, and toString.

### 4. What is a sealed class?
**Answer:** A sealed class restricts which classes can extend or implement it, improving code safety and maintainability.

### 5. How does pattern matching for instanceof work?
**Answer:** It allows type checks and casting in a single step, e.g., `if (obj instanceof String s)`.

### 6. What are the benefits of helpful NullPointerExceptions?
**Answer:** They show which variable was null, making debugging easier.

### 7. What is the difference between a record and a regular class?
**Answer:** Records are concise, immutable, and auto-generate boilerplate code; regular classes require manual implementation.

### 8. How do sealed interfaces differ from sealed classes?
**Answer:** Sealed interfaces restrict which classes can implement them, similar to sealed classes for inheritance.

### 9. What is the purpose of Shenandoah and ZGC?
**Answer:** Both are low-latency garbage collectors for better performance in large applications.

### 10. How does pattern matching for switch work?
**Answer:** It allows matching types and extracting values directly in switch statements.

---

**Happy Learning!**

