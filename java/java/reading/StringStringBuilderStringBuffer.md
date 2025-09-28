# String, StringBuilder, and StringBuffer in Java

This guide covers everything you need to know about `String`, `StringBuilder`, and `StringBuffer` in Java, from basics to advanced topics, with clear examples and interview questions.

---

## 1. String in Java

### What is a String?
- A `String` in Java is an object that represents a sequence of characters.
- Strings are immutable, meaning their values cannot be changed after creation.

### Creating Strings
```java
String s1 = "Hello";
String s2 = new String("World");
```

### String Immutability
```java
String s = "Hello";
s.concat(" World"); // returns a new String, does not change s
System.out.println(s); // Output: Hello
```

### Common String Methods
```java
String s = "Java Programming";
s.length();           // 16
s.charAt(5);          // 'P'
s.substring(5, 8);    // "Pro"
s.toLowerCase();      // "java programming"
s.toUpperCase();      // "JAVA PROGRAMMING"
s.replace("Java", "C++"); // "C++ Programming"
s.indexOf("a");      // 1
s.equals("Java Programming"); // true
```

### String Comparison
- Use `equals()` for value comparison.
- Use `==` for reference comparison.

### String Pool
- Java maintains a pool of strings for memory efficiency.
- Strings created with literals are stored in the pool.

---

## 2. StringBuilder in Java

### What is StringBuilder?
- `StringBuilder` is a mutable sequence of characters.
- Used for efficient string manipulation when thread safety is not required.

### Creating and Using StringBuilder
```java
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");
System.out.println(sb); // Output: Hello World
```

### Common StringBuilder Methods
```java
sb.append("!");
sb.insert(5, " Java");
sb.replace(0, 5, "Hi");
sb.delete(3, 7);
sb.reverse();
```

### Performance
- Faster than `String` for repeated modifications.
- Not thread-safe.

---

## 3. StringBuffer in Java

### What is StringBuffer?
- `StringBuffer` is similar to `StringBuilder` but is thread-safe.
- All methods are synchronized.

### Creating and Using StringBuffer
```java
StringBuffer sb = new StringBuffer("Hello");
sb.append(" World");
System.out.println(sb); // Output: Hello World
```

### Common StringBuffer Methods
```java
sb.append("!");
sb.insert(5, " Java");
sb.replace(0, 5, "Hi");
sb.delete(3, 7);
sb.reverse();
```

### Performance
- Slower than `StringBuilder` due to synchronization.
- Use when multiple threads modify the same string.

---

## 4. Differences Between String, StringBuilder, and StringBuffer

| Feature         | String         | StringBuilder     | StringBuffer      |
|----------------|---------------|------------------|------------------|
| Mutability     | Immutable     | Mutable          | Mutable          |
| Thread Safety  | Yes           | No               | Yes              |
| Performance    | Slow (for modifications) | Fast | Moderate (due to sync) |
| Use Case       | Constant text | Single-threaded  | Multi-threaded   |

---

## 5. Advanced Topics

### 5.1. String Interning
```java
String s1 = "Java";
String s2 = new String("Java");
String s3 = s2.intern();
System.out.println(s1 == s3); // true
```

### 5.2. Capacity and Efficiency
```java
StringBuilder sb = new StringBuilder(50); // initial capacity
sb.append("abc");
System.out.println(sb.capacity()); // 50
```

### 5.3. Conversion Between Types
```java
StringBuilder sb = new StringBuilder("Hello");
String str = sb.toString();
StringBuffer sbf = new StringBuffer(str);
```

### 5.4. Thread Safety Example
```java
StringBuffer sb = new StringBuffer();
Runnable r = () -> sb.append("A");
new Thread(r).start();
new Thread(r).start();
```

---

## 6. Interview Questions & Answers

**Q1: Why is String immutable in Java?**
- For security, synchronization, and performance reasons. It allows string pooling and safe sharing.

**Q2: When should you use StringBuilder or StringBuffer?**
- Use `StringBuilder` for single-threaded scenarios and `StringBuffer` for multi-threaded scenarios.

**Q3: What is the difference between `==` and `equals()` for strings?**
- `==` compares references, `equals()` compares values.

**Q4: How does String Pool work?**
- Java stores string literals in a pool to save memory. Duplicate literals point to the same object.

**Q5: Can you convert StringBuilder to StringBuffer?**
- Yes, via `toString()` and constructor: `new StringBuffer(sb.toString())`.

---

## 7. Practice Problems

**Problem 1:** Reverse a string using `StringBuilder` and `StringBuffer`.
**Problem 2:** Demonstrate thread safety by modifying a `StringBuffer` from multiple threads.
**Problem 3:** Show the difference between `==` and `equals()` for string comparison.
**Problem 4:** Write a method to check if a string is a palindrome using `StringBuilder`.

---

## 8. References
- [Java String Documentation](https://docs.oracle.com/javase/8/docs/api/java/lang/String.html)
- [Java StringBuilder Documentation](https://docs.oracle.com/javase/8/docs/api/java/lang/StringBuilder.html)
- [Java StringBuffer Documentation](https://docs.oracle.com/javase/8/docs/api/java/lang/StringBuffer.html)

---

This guide covers `String`, `StringBuilder`, and `StringBuffer` in Java from scratch to advanced, with examples, interview questions, and practice problems.

