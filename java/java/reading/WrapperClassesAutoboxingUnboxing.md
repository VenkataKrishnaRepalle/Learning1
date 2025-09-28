# Wrapper Classes, Autoboxing, and Unboxing in Java

This guide covers everything you need to know about wrapper classes, autoboxing, and unboxing in Java, from basics to advanced topics, with clear examples and interview questions.

---

## 1. Wrapper Classes in Java

### What are Wrapper Classes?
- Wrapper classes are object representations of primitive data types in Java.
- They allow primitives to be used as objects (e.g., in collections, generics).

### List of Wrapper Classes
| Primitive Type | Wrapper Class |
|---------------|--------------|
| byte          | Byte         |
| short         | Short        |
| int           | Integer      |
| long          | Long         |
| float         | Float        |
| double        | Double       |
| char          | Character    |
| boolean       | Boolean      |

### Example: Creating Wrapper Objects
```java
int a = 10;
Integer intObj = Integer.valueOf(a); // Explicit boxing
Integer intObj2 = new Integer(a);    // Deprecated, use valueOf
```

### Example: Using Wrapper Classes in Collections
```java
List<Integer> list = new ArrayList<>();
list.add(10); // Autoboxing
list.add(20);
System.out.println(list); // [10, 20]
```

---

## 2. Autoboxing in Java

### What is Autoboxing?
- Autoboxing is the automatic conversion of primitive types to their corresponding wrapper class objects by the Java compiler.

### Example: Autoboxing
```java
int a = 5;
Integer intObj = a; // Autoboxing
```

### When Does Autoboxing Occur?
- Assigning a primitive to a wrapper class variable
- Passing a primitive to a method expecting a wrapper class
- Adding primitives to collections (e.g., `List<Integer>`)

---

## 3. Unboxing in Java

### What is Unboxing?
- Unboxing is the automatic conversion of wrapper class objects to their corresponding primitive types by the Java compiler.

### Example: Unboxing
```java
Integer intObj = 10;
int a = intObj; // Unboxing
```

### When Does Unboxing Occur?
- Assigning a wrapper class object to a primitive variable
- Passing a wrapper class object to a method expecting a primitive

---

## 4. Advanced Topics

### 4.1. NullPointerException in Unboxing
- Unboxing a null wrapper object throws `NullPointerException`.
```java
Integer intObj = null;
int a = intObj; // Throws NullPointerException
```

### 4.2. Performance Considerations
- Autoboxing/unboxing can introduce performance overhead in tight loops or large collections.
- Prefer primitives when possible for performance-critical code.

### 4.3. Comparison Pitfalls
- Use `.equals()` for value comparison, not `==` (which compares references).
```java
Integer a = 100;
Integer b = 100;
System.out.println(a == b); // true (cached)
Integer c = 200;
Integer d = 200;
System.out.println(c == d); // false (not cached)
System.out.println(c.equals(d)); // true
```

### 4.4. Caching in Wrapper Classes
- Integer values between -128 and 127 are cached for performance.
- Other wrapper classes may have similar caching mechanisms.

---

## 5. Interview Questions & Answers

**Q1: Why do we need wrapper classes in Java?**
- To use primitives as objects (e.g., in collections, generics).

**Q2: What is autoboxing and when does it occur?**
- Automatic conversion of primitives to wrapper objects, occurs during assignment, method calls, and collections.

**Q3: What is unboxing and when does it occur?**
- Automatic conversion of wrapper objects to primitives, occurs during assignment and method calls.

**Q4: What happens if you unbox a null wrapper object?**
- Throws `NullPointerException`.

**Q5: How does comparison work with wrapper classes?**
- Use `.equals()` for value comparison, `==` for reference comparison.

---

## 6. Practice Problems

**Problem 1:** Demonstrate autoboxing and unboxing with all primitive types.
**Problem 2:** Show how a `NullPointerException` can occur during unboxing.
**Problem 3:** Compare two `Integer` objects using `==` and `.equals()` and explain the result.
**Problem 4:** Use wrapper classes in a generic collection and perform arithmetic operations.

---

## 7. References
- [Java Wrapper Classes Documentation](https://docs.oracle.com/javase/tutorial/java/data/numberclasses.html)
- [Autoboxing and Unboxing](https://docs.oracle.com/javase/tutorial/java/data/autoboxing.html)

---

This guide covers wrapper classes, autoboxing, and unboxing in Java from scratch to advanced, with examples, interview questions, and practice problems.

