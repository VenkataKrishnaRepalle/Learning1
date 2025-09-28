# Java 18+ Features: From Scratch to Advanced

---

## Table of Contents
1. [Introduction to Java 18+](#introduction-to-java-18)
2. [UTF-8 by Default](#utf-8-by-default)
3. [Simple Web Server](#simple-web-server)
4. [Pattern Matching for Switch](#pattern-matching-for-switch)
5. [Record Patterns](#record-patterns)
6. [Virtual Threads (Project Loom)](#virtual-threads-project-loom)
7. [Structured Concurrency](#structured-concurrency)
8. [Scoped Values](#scoped-values)
9. [Sequenced Collections](#sequenced-collections)
10. [Other Notable Features (Java 18+)](#other-notable-features-java-18)
11. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Java 18+
Java 18+ continues to modernize the language, focusing on performance, developer productivity, and new programming paradigms. Key features include UTF-8 as the default charset, a built-in simple web server, advanced pattern matching, record patterns, virtual threads, and more.

---

## UTF-8 by Default
Starting with Java 18, UTF-8 is the default charset for the JVM, ensuring consistent encoding across platforms.

**Example:**
```java
System.out.println(Charset.defaultCharset()); // UTF-8
```
**Benefit:** Simplifies internationalization and avoids encoding issues.

---

## Simple Web Server
Java 18 introduces a minimal web server for prototyping and testing.

**Example (CLI):**
```sh
java -m jdk.httpserver --directory . --port 8080
```
**Example (API):**
```java
HttpServer server = SimpleFileServer.createFileServer(
    new InetSocketAddress(8080),
    Path.of("."),
    SimpleFileServer.OutputLevel.INFO
);
server.start();
```
**Benefit:** No need for external dependencies for simple static file serving.

---

## Pattern Matching for Switch
Standardized in Java 21, allows type patterns and guards in switch statements.

**Example:**
```java
static String test(Object obj) {
    return switch (obj) {
        case String s -> "String: " + s;
        case Integer i when i > 0 -> "Positive int: " + i;
        case Integer i -> "Int: " + i;
        default -> "Unknown";
    };
}
```
**Benefit:** More expressive and safer switch statements.

---

## Record Patterns
Introduced in Java 19/21, allows deconstruction of record types in patterns.

**Example:**
```java
record Point(int x, int y) {}
Object obj = new Point(1, 2);

if (obj instanceof Point(int x, int y)) {
    System.out.println("x=" + x + ", y=" + y);
}
```
**Benefit:** Concise extraction of data from records.

---

## Virtual Threads (Project Loom)
Java 19/21 introduces lightweight threads for scalable concurrency.

**Example:**
```java
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> System.out.println("Hello from virtual thread!"));
}
```
**Benefit:** Handles millions of concurrent tasks efficiently.

---

## Structured Concurrency
Introduced in Java 19/21, simplifies concurrent programming by treating multiple tasks as a single unit.

**Example:**
```java
try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
    Future<String> user = scope.fork(() -> findUser());
    Future<Integer> order = scope.fork(() -> fetchOrder());
    scope.join();
    scope.throwIfFailed();
    System.out.println(user.resultNow() + order.resultNow());
}
```
**Benefit:** Easier error handling and cancellation in concurrent code.

---

## Scoped Values
Java 21 introduces Scoped Values for safe, efficient sharing of data within and across threads.

**Example:**
```java
ScopedValue<String> USER = ScopedValue.newInstance();
ScopedValue.where(USER, "Alice").run(() -> {
    System.out.println(USER.get()); // Alice
});
```
**Benefit:** Safer alternative to ThreadLocal.

---

## Sequenced Collections
Java 21 adds SequencedCollection, SequencedSet, and SequencedMap for collections with defined order.

**Example:**
```java
SequencedCollection<String> sc = new ArrayList<>();
sc.addFirst("first");
sc.addLast("last");
```
**Benefit:** Consistent ordering APIs for collections.

---

## Other Notable Features (Java 18+)
- **JEP 419: Foreign Function & Memory API (Java 19/20/21):** Interact with native code and memory safely.
- **JEP 430: String Templates (Java 21):** Safer, more flexible string interpolation.
- **JEP 408: Simple Web Server (Java 18):** Minimal web server.
- **JEP 425: Virtual Threads (Java 19/21):** Lightweight concurrency.
- **JEP 431: Sequenced Collections (Java 21):** Ordered collections.
- **JEP 443: Unnamed Patterns and Variables (Java 21):** Use `_` for unused variables in patterns.

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is the default charset in Java 18+?
**Answer:** UTF-8 is the default charset, ensuring consistent encoding.

### 2. How do you start a simple web server in Java 18?
**Answer:** Use the CLI command or SimpleFileServer API.

### 3. What are virtual threads and why are they important?
**Answer:** Virtual threads are lightweight threads for scalable concurrency, allowing millions of concurrent tasks.

### 4. Explain pattern matching for switch.
**Answer:** Allows type patterns and guards in switch statements for more expressive code.

### 5. What are record patterns?
**Answer:** Patterns that deconstruct record types, enabling concise data extraction.

### 6. How does structured concurrency improve concurrent programming?
**Answer:** Treats multiple tasks as a single unit, simplifying error handling and cancellation.

### 7. What are sequenced collections?
**Answer:** Collections with defined order, supporting addFirst/addLast operations.

### 8. How do scoped values differ from ThreadLocal?
**Answer:** Scoped values are safer and more efficient for sharing data within threads.

### 9. What is the Foreign Function & Memory API?
**Answer:** Allows safe interaction with native code and memory.

### 10. What are string templates in Java 21?
**Answer:** Provide safer, more flexible string interpolation.

---

**Happy Learning!**

