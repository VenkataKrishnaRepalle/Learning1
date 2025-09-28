# Java 8 Features: From Scratch to Advanced

---

## Table of Contents
1. [Introduction to Java 8](#introduction-to-java-8)
2. [Lambda Expressions](#lambda-expressions)
3. [Streams API](#streams-api)
4. [Functional Interfaces](#functional-interfaces)
5. [Default and Static Methods in Interfaces](#default-and-static-methods-in-interfaces)
6. [Optional Class](#optional-class)
7. [Date and Time API](#date-and-time-api)
8. [Other Notable Java 8 Features](#other-notable-java-8-features)
9. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Java 8
Java 8 is a major release that introduced functional programming features, new APIs, and significant improvements to the Java language and platform. It is widely adopted in industry and forms the basis for modern Java development.

---

## Lambda Expressions
Lambda expressions provide a clear and concise way to represent a method interface using an expression. They enable functional programming in Java.

**Syntax:**
```java
(parameters) -> expression
```
**Example:**
```java
Runnable r = () -> System.out.println("Hello, Lambda!");
r.run();
```
**Advanced Example:**
```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
names.forEach(name -> System.out.println(name));
```

---

## Streams API
Streams provide a declarative way to process collections of objects. They support functional-style operations such as filter, map, reduce, and more.

**Example:**
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
numbers.stream()
    .filter(n -> n % 2 == 0)
    .map(n -> n * n)
    .forEach(System.out::println); // Output: 4, 16
```
**Advanced Example (Parallel Streams):**
```java
numbers.parallelStream().forEach(System.out::println);
```

**Using Ternary Operator in Streams:**
The ternary operator (`condition ? valueIfTrue : valueIfFalse`) is commonly used in stream operations for conditional logic, such as mapping or filtering elements.

**Example:**
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
// Use ternary operator in map to label even/odd numbers
List<String> labels = numbers.stream()
    .map(n -> n % 2 == 0 ? "Even" : "Odd")
    .collect(Collectors.toList());
System.out.println(labels); // Output: [Odd, Even, Odd, Even, Odd]
```

### Types of Streams
Java 8 provides several types of streams, each suited for different use cases:

#### 1. Sequential Streams
- **Description:** Operations are performed sequentially, one element at a time.
- **Use Case:** Default for most collection processing.
- **Example:**
```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
names.stream().forEach(System.out::println); // Prints names sequentially
```

#### 2. Parallel Streams
- **Description:** Operations are performed in parallel, leveraging multiple CPU cores.
- **Use Case:** Useful for large data sets where parallelism can improve performance.
- **Example:**
```java
names.parallelStream().forEach(System.out::println); // May print names in any order
```

#### 3. Primitive Streams
- **Description:** Specialized streams for primitive types: IntStream, LongStream, DoubleStream.
- **Use Case:** Efficient processing of primitive values without boxing overhead.
- **Example:**
```java
IntStream.range(1, 5).forEach(System.out::println); // Prints 1 to 4
DoubleStream.of(1.1, 2.2, 3.3).map(d -> d * 2).forEach(System.out::println); // Prints 2.2, 4.4, 6.6
```

#### 4. Stream Sources
- **Description:** Streams can be created from various sources.
- **Use Case:** Flexible data processing from collections, arrays, files, etc.
- **Examples:**
```java
// From Arrays
String[] arr = {"A", "B", "C"};
Arrays.stream(arr).forEach(System.out::println);

// From Files
Files.lines(Paths.get("file.txt")).forEach(System.out::println); // Each line in file
```

### Intermediate Operations in Streams
Intermediate operations are operations that return a new stream and are used to transform, filter, or manipulate the elements of a stream. They are lazy, meaning they are not executed until a terminal operation is invoked. Multiple intermediate operations can be chained together.

**Common Intermediate Operations:**
- **filter:** Selects elements that match a given condition.
  ```java
  List<Integer> evens = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
  // Output: [2, 4]
  ```
- **map:** Transforms each element in the stream.
  ```java
  List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList());
  // Output: ["ALICE", "BOB", "CHARLIE"]
  ```
- **flatMap:** Flattens nested structures into a single stream.
  ```java
  List<List<String>> nested = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("c"));
  List<String> flat = nested.stream().flatMap(Collection::stream).collect(Collectors.toList());
  // Output: ["a", "b", "c"]
  ```
- **sorted:** Sorts the elements of the stream.
  ```java
  List<Integer> sorted = numbers.stream().sorted().collect(Collectors.toList());
  // Output: [1, 2, 3, 4, 5]
  ```
- **distinct:** Removes duplicate elements from the stream.
  ```java
  List<Integer> unique = Arrays.asList(1, 2, 2, 3).stream().distinct().collect(Collectors.toList());
  // Output: [1, 2, 3]
  ```
- **peek:** Performs an action for each element as it is processed (mainly for debugging).
  ```java
  numbers.stream().peek(System.out::println).collect(Collectors.toList());
  // Prints each number
  ```
- **limit:** Limits the stream to the first n elements.
  ```java
  List<Integer> firstTwo = numbers.stream().limit(2).collect(Collectors.toList());
  // Output: [1, 2]
  ```
- **skip:** Skips the first n elements of the stream.
  ```java
  List<Integer> skipped = numbers.stream().skip(2).collect(Collectors.toList());
  // Output: [3, 4, 5]
  ```

### Terminal Operations in Streams
Terminal operations produce a result or a side effect and close the stream. After a terminal operation is invoked, the stream cannot be reused.

**Common Terminal Operations:**
- **forEach:** Performs an action for each element in the stream.
  ```java
  names.stream().forEach(System.out::println);
  // Prints each name
  ```
- **collect:** Collects the elements of the stream into a collection or other data structure.
  ```java
  List<String> collected = names.stream().collect(Collectors.toList());
  // Output: ["Alice", "Bob", "Charlie"]
  ```
- **reduce:** Combines elements of the stream to produce a single result.
  ```java
  int sum = numbers.stream().reduce(0, Integer::sum);
  // Output: 15
  ```
- **count:** Returns the number of elements in the stream.
  ```java
  long count = numbers.stream().count();
  // Output: 5
  ```
- **min / max:** Returns the minimum or maximum element according to a comparator.
  ```java
  int min = numbers.stream().min(Integer::compare).get();
  int max = numbers.stream().max(Integer::compare).get();
  // Output: min=1, max=5
  ```
- **anyMatch / allMatch / noneMatch:** Checks if any, all, or none of the elements match a given predicate.
  ```java
  boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0); // true
  boolean allPositive = numbers.stream().allMatch(n -> n > 0); // true
  boolean noneNegative = numbers.stream().noneMatch(n -> n < 0); // true
  ```
- **findFirst / findAny:** Returns the first or any element from the stream (useful in parallel streams).
  ```java
  int first = numbers.stream().findFirst().get(); // 1
  int any = numbers.stream().findAny().get(); // 1 (or any element in parallel)
  ```

---

## Functional Interfaces
A functional interface is an interface with a single abstract method. Java 8 introduced several built-in functional interfaces in `java.util.function` package (Predicate, Function, Consumer, Supplier, etc.).

**Example:**
```java
@FunctionalInterface
interface MyFunc {
    void execute();
}
MyFunc f = () -> System.out.println("Executed!");
f.execute();
```
**Built-in Example:**
```java
Predicate<String> isEmpty = String::isEmpty;
System.out.println(isEmpty.test("")); // true
```

---

## Default and Static Methods in Interfaces
Java 8 allows interfaces to have default and static methods with implementations.

**Example:**
```java
interface Vehicle {
    default void start() {
        System.out.println("Vehicle started");
    }
    static void info() {
        System.out.println("Vehicle interface");
    }
}
```

---

## Optional Class
Optional is a container object which may or may not contain a non-null value. It helps avoid null pointer exceptions.

**Example:**
```java
Optional<String> opt = Optional.ofNullable(null);
System.out.println(opt.isPresent()); // false
System.out.println(opt.orElse("Default")); // Default
```
**Advanced Example:**
```java
opt.ifPresent(System.out::println);
```

---

## Date and Time API
Java 8 introduced a new date and time API in `java.time` package, which is immutable and thread-safe.

**Example:**
```java
LocalDate today = LocalDate.now();
LocalTime time = LocalTime.now();
LocalDateTime dateTime = LocalDateTime.now();
System.out.println(today + " " + time + " " + dateTime);
```
**Advanced Example:**
```java
LocalDate nextWeek = today.plusWeeks(1);
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
System.out.println(nextWeek.format(formatter));
```

---

## Other Notable Java 8 Features
- **Collectors:** Used to collect stream results (e.g., toList, toSet, joining).
    ```java
    List<String> upper = names.stream().map(String::toUpperCase).collect(Collectors.toList());
    ```
- **Parallel Streams:** For parallel processing of data.
- **Nashorn JavaScript Engine:** Allows execution of JavaScript code on the JVM.
- **Base64 Encoding/Decoding:** New API in `java.util.Base64`.

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What are lambda expressions and why are they important in Java 8?
**Answer:** Lambda expressions provide a concise way to represent functional interfaces, enabling functional programming and simplifying code, especially for event handling and collection processing.

### 2. What is a functional interface? Give examples.
**Answer:** An interface with a single abstract method. Examples: Runnable, Comparator, Predicate, Function, Consumer, Supplier.

### 3. How does the Streams API improve collection processing?
**Answer:** Streams allow declarative, functional-style operations on collections, making code more readable, concise, and efficient (supports parallelism).

### 4. What is the difference between map and flatMap in streams?
**Answer:** `map` transforms each element, `flatMap` flattens nested structures (e.g., List<List<T>> to List<T>).

### 5. How do you avoid NullPointerException using Optional?
**Answer:** Optional provides methods like `isPresent()`, `orElse()`, and `ifPresent()` to safely handle potentially null values.

### 6. What are default and static methods in interfaces?
**Answer:** Default methods provide a body in interfaces, allowing backward compatibility. Static methods are utility methods in interfaces.

### 7. How is the new Date/Time API better than java.util.Date?
**Answer:** The new API is immutable, thread-safe, and provides a comprehensive set of operations for date/time manipulation.

### 8. How do you create a stream from a collection?
**Answer:** Use `collection.stream()` or `collection.parallelStream()`.

### 9. What is the purpose of the Predicate functional interface?
**Answer:** Predicate represents a boolean-valued function, commonly used for filtering in streams.

### 10. How do you use method references in Java 8?
**Answer:** Method references use `Class::method` syntax, e.g., `System.out::println` in streams.

### 11. What is the difference between findFirst and findAny in streams?
**Answer:** `findFirst` returns the first element, `findAny` may return any element (useful in parallel streams).

### 12. How do you process data in parallel using streams?
**Answer:** Use `parallelStream()` or `stream().parallel()`.

### 13. What is the use of Collectors in Java 8?
**Answer:** Collectors are used to accumulate stream elements into collections, strings, maps, etc.

### 14. How do you format dates using the new Date/Time API?
**Answer:** Use `DateTimeFormatter` with `format()` method.

### 15. What are some common pitfalls when using Java 8 features?
**Answer:**
- Overusing streams for simple tasks
- Not handling Optionals properly
- Ignoring performance implications of parallel streams
- Misusing default methods in interfaces

---

### Interview Questions & Answers: Intermediate and Terminal Operations in Streams

#### 1. What are intermediate operations in Java Streams?
**Answer:** Intermediate operations are stream operations that return another stream and are used to transform, filter, or manipulate elements. They are lazy and only executed when a terminal operation is invoked. Examples include `filter`, `map`, `flatMap`, `sorted`, `distinct`, `peek`, `limit`, and `skip`.

#### 2. What are terminal operations in Java Streams?
**Answer:** Terminal operations produce a result or side effect and close the stream. After a terminal operation, the stream cannot be reused. Examples include `forEach`, `collect`, `reduce`, `count`, `min`, `max`, `anyMatch`, `allMatch`, `noneMatch`, `findFirst`, and `findAny`.

#### 3. Can you chain multiple intermediate operations? Give an example.
**Answer:** Yes, multiple intermediate operations can be chained together. For example:
```java
List<String> result = names.stream()
    .filter(name -> name.length() > 3)
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());
```

#### 4. What is the difference between `map` and `flatMap`?
**Answer:** `map` transforms each element and returns a stream of the same structure, while `flatMap` flattens nested structures into a single stream. For example, `map` on a list of lists returns a stream of lists, while `flatMap` returns a stream of elements.

#### 5. What does the `peek` operation do, and when should you use it?
**Answer:** `peek` allows you to perform an action on each element as it passes through the stream, mainly for debugging or logging. It should not be used for modifying elements.

#### 6. What happens if you try to reuse a stream after a terminal operation?
**Answer:** You will get an `IllegalStateException` because streams cannot be reused after a terminal operation.

#### 7. How does `reduce` work as a terminal operation?
**Answer:** `reduce` combines elements of the stream to produce a single result, such as summing numbers or concatenating strings. Example:
```java
int sum = numbers.stream().reduce(0, Integer::sum);
```

#### 8. What is the difference between `findFirst` and `findAny`?
**Answer:** `findFirst` returns the first element in the stream, while `findAny` may return any element, especially useful in parallel streams for performance.

#### 9. How do `anyMatch`, `allMatch`, and `noneMatch` differ?
**Answer:**
- `anyMatch`: Returns true if any element matches the predicate.
- `allMatch`: Returns true if all elements match the predicate.
- `noneMatch`: Returns true if no elements match the predicate.

#### 10. Why are intermediate operations considered lazy?
**Answer:** Because they do not process data until a terminal operation is called. This allows for optimization and efficient processing.

---

### Interview Questions & Answers: Parallel Streams, Custom Collectors, Grouping/Partitioning, FlatMap

#### 1. What is a parallel stream and when should you use it?
**Answer:** A parallel stream executes stream operations concurrently using multiple CPU cores, which can improve performance for large datasets. Use it when operations are independent, thread-safe, and the overhead of parallelism is justified.

#### 2. How do you create a custom collector in Java Streams?
**Answer:** You can use the `Collector` interface or built-in methods like `Collectors.joining`, `Collectors.toMap`, etc. For example, `Collectors.joining(", ")` concatenates strings with a delimiter.

#### 3. What is the difference between grouping and partitioning in streams?
**Answer:** Grouping (`groupingBy`) organizes elements into groups based on a classifier (e.g., string length), while partitioning (`partitioningBy`) splits elements into two groups based on a predicate (e.g., even/odd).

#### 4. How does `flatMap` differ from `map` in streams?
**Answer:** `map` transforms each element and returns a stream of streams if the transformation produces collections, while `flatMap` flattens these into a single stream of elements, making it easier to process nested structures.

#### 5. Give an example where `flatMap` is useful in real-world scenarios.
**Answer:** When you have a list of sentences and want a list of all words, you can use `flatMap` to split each sentence into words and flatten them into a single list.
```java
List<String> sentences = Arrays.asList("Hello World", "Java Streams");
List<String> words = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
    .collect(Collectors.toList());
// Output: ["Hello", "World", "Java", "Streams"]
```

#### 6. What are the risks of using parallel streams?
**Answer:** Risks include thread-safety issues, unpredictable order, increased overhead for small datasets, and potential performance degradation if used inappropriately.

---

**Happy Learning!**
