# Java 11 Features: From Scratch to Advanced

---

## Table of Contents
1. [Introduction to Java 11](#introduction-to-java-11)
2. [New String Methods](#new-string-methods)
3. [New Files Methods](#new-files-methods)
4. [Local-Variable Syntax for Lambda Parameters](#local-variable-syntax-for-lambda-parameters)
5. [HTTP Client API](#http-client-api)
6. [Other Notable Java 11 Features](#other-notable-java-11-features)
7. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Java 11
Java 11, released in September 2018, is a Long-Term Support (LTS) release. It introduced several important features and API enhancements, making Java more modern and developer-friendly. Key areas include new String and Files methods, improved lambda syntax, and a standardized HTTP Client API.

---

## New String Methods
Java 11 added several useful methods to the `String` class:

### 1. `isBlank()`
Checks if a string is empty or contains only whitespace.
```java
System.out.println(" ".isBlank()); // true
System.out.println("abc".isBlank()); // false
```

### 2. `lines()`
Returns a stream of lines extracted from the string.
```java
String multiline = "Hello\nWorld\nJava";
multiline.lines().forEach(System.out::println);
```

### 3. `strip()`, `stripLeading()`, `stripTrailing()`
Removes whitespace (Unicode aware).
```java
System.out.println("  Java  ".strip()); // "Java"
System.out.println("  Java  ".stripLeading()); // "Java  "
System.out.println("  Java  ".stripTrailing()); // "  Java"
```

### 4. `repeat(int count)`
Repeats the string multiple times.
```java
System.out.println("Hi ".repeat(3)); // "Hi Hi Hi "
```

---

## New Files Methods
Java 11 enhanced the `Files` class in `java.nio.file`:

### 1. `Files.readString(Path)` and `Files.writeString(Path, String)`
Simplifies reading and writing text files.
```java
Path path = Paths.get("test.txt");
Files.writeString(path, "Hello Java 11!");
String content = Files.readString(path);
System.out.println(content); // "Hello Java 11!"
```

---

## Local-Variable Syntax for Lambda Parameters
Java 11 allows the use of `var` in lambda parameters, improving readability and enabling annotations.

**Example:**
```java
List<String> names = List.of("Alice", "Bob");
names.stream().map((var name) -> name.toUpperCase()).forEach(System.out::println);
```

**Advanced Example (with annotation):**
```java
BiFunction<Integer, Integer, Integer> add = (@Nonnull var a, @Nonnull var b) -> a + b;
```

---

## HTTP Client API
Java 11 standardizes the HTTP Client API (`java.net.http`), supporting HTTP/2, asynchronous requests, and more.

**Basic Example:**
```java
HttpClient client = HttpClient.newHttpClient();
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://api.github.com"))
    .build();
HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
System.out.println(response.body());
```

**Async Example:**
```java
client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
      .thenApply(HttpResponse::body)
      .thenAccept(System.out::println);
```

---

## Other Notable Java 11 Features
- **Removal of Deprecated APIs:** Many outdated APIs removed (e.g., `Applet`, `java.se.ee` module).
- **Flight Recorder:** Low-overhead data collection for profiling and diagnostics.
- **Nest-Based Access Control:** Improves access between nested classes.
- **ZGC (Experimental):** Scalable low-latency garbage collector.
- **Unicode 10 Support:** Updated Unicode support for internationalization.

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What are the new String methods in Java 11?
**Answer:** `isBlank()`, `lines()`, `strip()`, `stripLeading()`, `stripTrailing()`, and `repeat(int)`.

### 2. How does `Files.readString()` differ from previous file reading methods?
**Answer:** It simplifies reading file content as a single string, reducing boilerplate code.

### 3. Can you use `var` in lambda parameters in Java 11? Why is it useful?
**Answer:** Yes. It allows type inference and enables annotations on lambda parameters.

### 4. What is the Java 11 HTTP Client API? How is it better than `HttpURLConnection`?
**Answer:** It's a modern, non-blocking, HTTP/2-capable API for HTTP requests, easier and more powerful than `HttpURLConnection`.

### 5. What is nest-based access control?
**Answer:** It allows nested classes to access each other's private members, improving encapsulation and performance.

### 6. What is Flight Recorder in Java 11?
**Answer:** A built-in profiling and diagnostics tool for collecting JVM data with minimal overhead.

### 7. What is ZGC?
**Answer:** Z Garbage Collector is a scalable, low-latency garbage collector introduced as experimental in Java 11.

### 8. What deprecated APIs were removed in Java 11?
**Answer:** APIs like `Applet`, `java.se.ee` module, and others were removed to clean up the platform.

### 9. How does `strip()` differ from `trim()`?
**Answer:** `strip()` is Unicode-aware, while `trim()` only removes ASCII whitespace.

### 10. How do you perform asynchronous HTTP requests in Java 11?
**Answer:** Using `HttpClient.sendAsync()` with CompletableFuture.

---

**Happy Learning!**

