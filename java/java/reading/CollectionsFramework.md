# Java Collections Framework: List, Set, Map, Queue, Stack, ArrayList, LinkedList, HashSet, HashMap, etc.

This guide covers the Java Collections Framework from scratch to advanced, including all major interfaces and classes, with examples, diagrams, interview questions, and best practices.

---

## 1. Introduction to Collections Framework
- The Collections Framework provides a set of classes and interfaces for storing and manipulating groups of data as a single unit (collection).
- Key benefits: reusable data structures, algorithms, type safety (with generics), and improved performance.

---

## 2. Core Interfaces

| Interface | Description |
|-----------|-------------|
| Collection| Root interface for List, Set, and Queue |
| List      | Ordered collection, allows duplicates |
| Set       | Unordered collection, no duplicates |
| Map       | Key-value pairs, no duplicate keys |
| Queue     | FIFO structure, used for processing elements |
| Deque     | Double-ended queue |

---

## 3. List Interface and Implementations

### List
- Ordered, allows duplicates, indexed access.

### ArrayList
- Dynamic array, fast random access, slow insert/delete in middle.
```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
System.out.println(list.get(0)); // "A"
```

### LinkedList
- Doubly-linked list, fast insert/delete, slower random access.
```java
List<String> linkedList = new LinkedList<>();
linkedList.add("X");
linkedList.add("Y");
linkedList.remove("X");
```

### Vector
- Synchronized, legacy, rarely used.

### Stack
- LIFO structure, extends Vector.
```java
Stack<Integer> stack = new Stack<>();
stack.push(1);
stack.push(2);
System.out.println(stack.pop()); // 2
```

---

## 4. Set Interface and Implementations

### Set
- No duplicates, unordered.

### HashSet
- Backed by hash table, fast operations, no order.
```java
Set<String> set = new HashSet<>();
set.add("A");
set.add("B");
set.add("A"); // ignored
System.out.println(set); // [A, B]
```

### LinkedHashSet
- Maintains insertion order.

### TreeSet
- Sorted order, backed by Red-Black tree.
```java
Set<Integer> treeSet = new TreeSet<>();
treeSet.add(5);
treeSet.add(2);
treeSet.add(8);
System.out.println(treeSet); // [2, 5, 8]
```

---

## 5. Map Interface and Implementations

### Map
- Key-value pairs, no duplicate keys.

### HashMap
- Fast, unordered, allows one null key and multiple null values.
```java
Map<String, Integer> map = new HashMap<>();
map.put("A", 1);
map.put("B", 2);
System.out.println(map.get("A")); // 1
```

### LinkedHashMap
- Maintains insertion order.

### TreeMap
- Sorted by keys.
```java
Map<Integer, String> treeMap = new TreeMap<>();
treeMap.put(3, "C");
treeMap.put(1, "A");
treeMap.put(2, "B");
System.out.println(treeMap); // {1=A, 2=B, 3=C}
```

---

## 6. Queue and Deque

### Queue
- FIFO, used for processing elements.

### PriorityQueue
- Elements ordered by natural order or comparator.
```java
Queue<Integer> pq = new PriorityQueue<>();
pq.add(10);
pq.add(5);
pq.add(20);
System.out.println(pq.poll()); // 5
```

### Deque
- Double-ended queue, can add/remove from both ends.
```java
Deque<String> deque = new ArrayDeque<>();
deque.addFirst("A");
deque.addLast("B");
System.out.println(deque); // [A, B]
```

---

## 7. Common Operations
- add, remove, contains, size, clear, isEmpty, iterator, forEach, stream

---

## 8. Generics in Collections
- Type safety, prevents runtime errors.
```java
List<Integer> intList = new ArrayList<>();
intList.add(10);
// intList.add("String"); // Compile error
```

---

## 9. Synchronization and Thread Safety
- Most collections are not thread-safe (except Vector, Hashtable).
- Use `Collections.synchronizedList()` or `ConcurrentHashMap` for thread safety.

---

## 10. Advanced Topics

### Fail-Fast vs Fail-Safe
- Fail-fast: throws `ConcurrentModificationException` (e.g., ArrayList iterator)
- Fail-safe: works on a copy (e.g., ConcurrentHashMap iterator)

### Immutable Collections
- Use `Collections.unmodifiableList()` or Java 9+ factory methods (`List.of()`, `Set.of()`, `Map.of()`).

### Custom Sorting
```java
List<String> names = Arrays.asList("John", "Alice", "Bob");
names.sort(Comparator.naturalOrder());
System.out.println(names); // [Alice, Bob, John]
```

---

## 11. Interview Questions & Answers

**Q1: Difference between ArrayList and LinkedList?**
- ArrayList: fast random access, slow insert/delete in middle. LinkedList: fast insert/delete, slow random access.

**Q2: How does HashSet ensure uniqueness?**
- Uses hashCode and equals methods.

**Q3: Can a HashMap have null keys/values?**
- One null key, multiple null values allowed.

**Q4: What is fail-fast behavior?**
- Iterator throws exception if collection is modified during iteration.

**Q5: How to make a collection thread-safe?**
- Use synchronized wrappers or concurrent collections.

---

## 12. Practice Problems

**Problem 1:** Create a program using ArrayList, LinkedList, and HashSet.
**Problem 2:** Demonstrate fail-fast behavior with ArrayList iterator.
**Problem 3:** Sort a list of custom objects using Comparator.
**Problem 4:** Use a PriorityQueue to process tasks by priority.
**Problem 5:** Implement a simple LRU cache using LinkedHashMap.

---

## 13. References
- [Java Collections Framework Documentation](https://docs.oracle.com/javase/tutorial/collections/)
- [Collections API Reference](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Collections.html)

---

This guide covers the Java Collections Framework from scratch to advanced, with examples, interview questions, and practice problems.

