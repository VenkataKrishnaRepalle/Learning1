# Java 10 Features: From Scratch to Advanced

---

## Table of Contents
1. [Introduction to Java 10](#introduction-to-java-10)
2. [Local Variable Type Inference (`var`)](#local-variable-type-inference-var)
3. [Optional.orElseThrow](#optionalorelsethrow)
4. [Other Notable Java 10 Features](#other-notable-java-10-features)
5. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Java 10
Java 10, released in March 2018, was a short-term release but introduced several important features, most notably local variable type inference (`var`). It also brought enhancements to the Optional API and other JVM improvements.

---

## Local Variable Type Inference (`var`)
Java 10 introduced the `var` keyword, allowing local variables to be declared without explicitly specifying their type. The compiler infers the type from the initializer.

**Key Points:**
- Only for local variables (not fields, method parameters, or return types).
- Improves code readability and reduces verbosity.
- Type is still checked at compile time.

**Basic Example:**
```java
var message = "Hello, Java 10!"; // inferred as String
var number = 42;                  // inferred as int
var list = new ArrayList<String>(); // inferred as ArrayList<String>
```

**Advanced Example:**
```java
var map = new HashMap<String, List<Integer>>();
map.put("evens", Arrays.asList(2, 4, 6));
map.put("odds", Arrays.asList(1, 3, 5));
```

**Limitations:**
- Cannot be used for method parameters, return types, or class fields.
- The initializer must provide enough information for type inference.

---

## Optional.orElseThrow
Java 10 added the `orElseThrow()` method to the `Optional` class, which throws `NoSuchElementException` if a value is not present. This is now the preferred way to get a value or throw an exception.

**Example:**
```java
Optional<String> opt = Optional.ofNullable(null);
String value = opt.orElseThrow(); // Throws NoSuchElementException
```

**Advanced Example:**
```java
Optional<String> opt = Optional.of("Java 10");
String value = opt.orElseThrow(); // Returns "Java 10"
```

**Custom Exception Example:**
```java
Optional<String> opt = Optional.ofNullable(null);
String value = opt.orElseThrow(() -> new IllegalArgumentException("Value not present"));
```

---

## Other Notable Java 10 Features
- **Application Class-Data Sharing (AppCDS):** Improves JVM startup and footprint by sharing class metadata across applications.
- **Garbage Collector Interface:** Allows easier integration of new garbage collectors.
- **Thread-Local Handshakes:** Improves JVM performance and responsiveness.
- **Root Certificates:** Includes default root certificates for improved security.
- **Heap Allocation on Alternative Memory Devices:** Useful for cloud and container environments.

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is the `var` keyword in Java 10?
**Answer:** `var` enables local variable type inference, allowing the compiler to determine the variable's type from its initializer.

### 2. Where can you use `var` in Java?
**Answer:** Only for local variables inside methods, constructors, and blocks. Not for fields, method parameters, or return types.

### 3. What are the benefits and limitations of using `var`?
**Answer:** Benefits: reduces verbosity, improves readability. Limitations: cannot be used for fields, parameters, or return types; initializer must provide enough type information.

### 4. How does `Optional.orElseThrow()` work?
**Answer:** Returns the value if present, otherwise throws `NoSuchElementException` (or a custom exception if provided).

### 5. How is `orElseThrow()` different from `get()` in Optional?
**Answer:** `get()` is deprecated for this use; `orElseThrow()` is the preferred, more explicit way to throw if absent.

### 6. Can you use `var` with lambda expressions?
**Answer:** No, `var` cannot be used as a lambda parameter type in Java 10 (this is supported in Java 11+).

### 7. What is Application Class-Data Sharing (AppCDS)?
**Answer:** A feature that allows sharing of class metadata across JVMs to improve startup time and reduce memory footprint.

### 8. What JVM improvements were introduced in Java 10?
**Answer:** Garbage Collector Interface, Thread-Local Handshakes, Heap Allocation on Alternative Memory Devices, and Root Certificates.

### 9. How does `var` affect code readability and maintainability?
**Answer:** It can improve readability by reducing boilerplate, but overuse may make code harder to understand if types are not obvious.

### 10. What happens if the initializer for `var` does not provide enough type information?
**Answer:** The compiler will throw an error, as it cannot infer the type.

---

**Happy Learning!**

