# Java 9 Features: From Scratch to Advanced

---

## Table of Contents
1. [Introduction to Java 9](#introduction-to-java-9)
2. [Modules System (Project Jigsaw)](#modules-system-project-jigsaw)
3. [JShell (Java Shell)](#jshell-java-shell)
4. [Stream API Improvements](#stream-api-improvements)
5. [Private Methods in Interfaces](#private-methods-in-interfaces)
6. [Other Notable Java 9 Features](#other-notable-java-9-features)
7. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Java 9
Java 9, released in September 2017, introduced several major features and enhancements to the Java language and platform, focusing on modularity, developer productivity, and API improvements.

---

## Modules System (Project Jigsaw)
The Java Platform Module System (JPMS) enables modular programming in Java, allowing you to break applications into reusable modules with explicit dependencies and encapsulation.

**Key Concepts:**
- `module-info.java` file defines a module.
- Modules can export packages and require other modules.
- Improves maintainability, security, and performance.

**Example:**
```java
// module-info.java
module com.example.myapp {
    exports com.example.myapp.api;
    requires java.sql;
}
```

**Advanced Example:**
- Split a large monolithic application into smaller modules.
- Use `requires transitive` and `opens` for advanced module relationships.

---

## JShell (Java Shell)
JShell is an interactive REPL (Read-Eval-Print Loop) tool introduced in Java 9 for quickly testing Java code snippets without creating full classes or projects.

**Usage:**
- Start JShell from the command line: `jshell`
- Type and execute Java code interactively.

**Example:**
```text
jshell> int x = 5;
jshell> System.out.println(x * 2);
10
```

**Advanced Usage:**
- Define methods, classes, and import packages on the fly.
- Use `/save`, `/open`, `/list` commands for session management.

---

## Stream API Improvements
Java 9 enhanced the Stream API with new methods for more flexible and concise stream operations.

**New Methods:**
- `takeWhile(Predicate)`
- `dropWhile(Predicate)`
- `ofNullable(T)`
- Improved `Optional` methods: `ifPresentOrElse`, `stream`

**Examples:**
```java
List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 0, 6);
// takeWhile: stops when predicate fails
nums.stream().takeWhile(n -> n > 0).forEach(System.out::println); // Output: 1, 2, 3, 4, 5

// dropWhile: skips while predicate is true
nums.stream().dropWhile(n -> n > 0).forEach(System.out::println); // Output: 0, 6

// ofNullable: creates a stream of one element or empty
Stream.ofNullable(null).count(); // Output: 0
Stream.ofNullable("Hello").forEach(System.out::println); // Output: Hello
```

---

## Private Methods in Interfaces
Java 9 allows interfaces to have private methods, enabling code reuse within default and static methods in interfaces.

**Example:**
```java
interface MyInterface {
    default void show() {
        log("Showing...");
    }
    private void log(String msg) {
        System.out.println(msg);
    }
}
```

**Advanced Usage:**
- Use private helper methods to avoid code duplication in multiple default/static methods.

---

## Other Notable Java 9 Features
- **Collection Factory Methods:**
    - `List.of()`, `Set.of()`, `Map.of()` for immutable collections.
    ```java
    List<String> list = List.of("A", "B", "C");
    Map<String, Integer> map = Map.of("A", 1, "B", 2);
    ```
- **Improved Process API:**
    - Enhanced control and information for OS processes (`ProcessHandle`, etc.).
- **Stack-Walking API:**
    - Efficient stack trace analysis (`StackWalker`).
- **Multi-Release JARs:**
    - Support for version-specific class files in JARs.
- **Deprecation of some older APIs and features.**

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is the Java Platform Module System (JPMS) and why is it important?
**Answer:** JPMS enables modular programming, improves encapsulation, maintainability, and performance by allowing explicit dependencies and package exports.

### 2. How do you define a module in Java 9?
**Answer:** By creating a `module-info.java` file that specifies exported packages and required modules.

### 3. What is JShell and how does it help developers?
**Answer:** JShell is a REPL tool for interactively running Java code snippets, making prototyping and learning faster and easier.

### 4. What are the new Stream API methods in Java 9?
**Answer:** `takeWhile`, `dropWhile`, and `ofNullable` are new methods for more flexible stream processing.

### 5. How do `takeWhile` and `dropWhile` differ from `filter`?
**Answer:** `takeWhile` and `dropWhile` operate based on the order of elements and stop/skip at the first predicate failure, while `filter` checks all elements independently.

### 6. What is the purpose of private methods in interfaces?
**Answer:** To enable code reuse and encapsulation within default and static methods in interfaces.

### 7. How do you create an immutable list in Java 9?
**Answer:** Using `List.of()` factory method.

### 8. What is a multi-release JAR?
**Answer:** A JAR file that contains version-specific class files for different Java versions.

### 9. How has the Process API improved in Java 9?
**Answer:** It provides better control and information about OS processes via `ProcessHandle` and related classes.

### 10. What is StackWalker and why is it useful?
**Answer:** StackWalker is an API for efficient stack trace analysis, useful for debugging and monitoring.

---

**Happy Learning!**

