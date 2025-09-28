# Generics, Generic Classes & Methods, Bounded Types, Wildcards

---

## 1. Introduction to Generics

Generics were introduced in Java 5 to enable types (classes and methods) to operate on objects of various types while providing compile-time type safety. They allow you to write more flexible and reusable code.

**Example (Without Generics):**
```java
List list = new ArrayList();
list.add("Hello");
list.add(123); // No error at compile time
String s = (String) list.get(1); // Runtime error!
```

**Example (With Generics):**
```java
List<String> list = new ArrayList<>();
list.add("Hello");
list.add(123); // Compile-time error
String s = list.get(0); // Safe
```

---

## 2. Why Use Generics?
- **Type Safety:** Detects errors at compile time.
- **Code Reusability:** Write code that works with any type.
- **Elimination of Type Casting:** No need for explicit casting.

---

## 3. Generic Classes

A generic class is defined with a type parameter.

**Syntax:**
```java
class Box<T> {
    private T value;
    public void set(T value) { this.value = value; }
    public T get() { return value; }
}
```

**Usage:**
```java
Box<Integer> intBox = new Box<>();
intBox.set(10);
System.out.println(intBox.get()); // 10

Box<String> strBox = new Box<>();
strBox.set("Hello");
System.out.println(strBox.get()); // Hello
```

---

## 4. Generic Methods

Methods can also be generic, independent of the class.

**Syntax:**
```java
public <T> void printArray(T[] array) {
    for (T elem : array) {
        System.out.println(elem);
    }
}
```

**Usage:**
```java
printArray(new Integer[]{1, 2, 3});
printArray(new String[]{"A", "B", "C"});
```

---

## 5. Bounded Types

You can restrict the types that can be used as type arguments.

### Upper Bound (`extends`)
```java
class NumberBox<T extends Number> {
    private T num;
    public void set(T num) { this.num = num; }
    public T get() { return num; }
}
```
**Usage:**
```java
NumberBox<Integer> intBox = new NumberBox<>();
NumberBox<Double> doubleBox = new NumberBox<>();
// NumberBox<String> strBox = new NumberBox<>(); // Compile-time error
```

### Lower Bound (`super`)
Lower bounds are used with wildcards (see below).

---

## 6. Wildcards

Wildcards allow for more flexible method parameters.

### Unbounded Wildcard (`?`)
```java
public void printList(List<?> list) {
    for (Object elem : list) {
        System.out.println(elem);
    }
}
```

### Upper Bounded Wildcard (`? extends Type`)
```java
public void sumNumbers(List<? extends Number> list) {
    double sum = 0;
    for (Number num : list) {
        sum += num.doubleValue();
    }
    System.out.println(sum);
}
```

### Lower Bounded Wildcard (`? super Type`)
```java
public void addIntegers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
}
```

---

## 7. Advanced Examples & Best Practices

### Multiple Type Parameters
```java
class Pair<K, V> {
    private K key;
    private V value;
    // ...
}
Pair<String, Integer> pair = new Pair<>("Age", 30);
```

### Generic Interface
```java
interface Processor<T> {
    void process(T t);
}
```

### Wildcards in Collections
```java
List<? extends Number> numbers = new ArrayList<Integer>();
// numbers.add(10); // Error: can't add
List<? super Integer> ints = new ArrayList<Number>();
ints.add(10); // Allowed
```

---

## 8. Common Pitfalls
- **Type Erasure:** Generic type information is removed at runtime.
- **Cannot Instantiate Generic Types:** `new T()` is not allowed.
- **Static Members:** Cannot use type parameters in static contexts.
- **Arrays of Parameterized Types:** `new List<String>[10]` is not allowed.

---

## 9. Summary
- Generics provide type safety and reusability.
- Use generic classes and methods for flexible code.
- Bounded types restrict type parameters.
- Wildcards (`?`, `? extends`, `? super`) allow flexible method signatures.

---

## References
- [Java Generics Documentation](https://docs.oracle.com/javase/tutorial/java/generics/index.html)
- [Effective Java, Joshua Bloch]

