# JVM, JDK, JRE, and Garbage Collector in Java

This guide covers the fundamentals and advanced concepts of JVM, JDK, JRE, and Garbage Collector in Java, with clear explanations and examples.

---

## 1. JVM (Java Virtual Machine)

### What is JVM?
- JVM stands for Java Virtual Machine.
- It is an abstract computing machine that enables a computer to run Java programs.
- JVM interprets compiled Java bytecode (.class files) and executes them on the host machine.

### Key Responsibilities
- Loads code
- Verifies code
- Executes code
- Provides runtime environment
- Manages memory (including garbage collection)

### JVM Architecture
- **Class Loader Subsystem:** Loads class files.
- **Runtime Data Areas:** Method Area, Heap, Stack, PC Register, Native Method Stack.
- **Execution Engine:** Interprets bytecode, uses JIT compiler for optimization.
- **Native Method Interface:** Interacts with native libraries (C/C++).
- **Garbage Collector:** Manages memory cleanup.

### Example
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, JVM!");
    }
}
```
- The above code is compiled to bytecode and executed by the JVM.

---

## 2. JDK (Java Development Kit)

### What is JDK?
- JDK stands for Java Development Kit.
- It is a software development kit used to develop Java applications.
- JDK includes JRE, compiler (`javac`), debugger, and other development tools.

### Components
- **JRE (Java Runtime Environment)**
- **Development Tools:** Compiler, debugger, JavaDoc, etc.
- **Libraries:** Core Java libraries (collections, IO, networking, etc.)

### Example
- To compile a Java file:
```sh
javac HelloWorld.java
```
- To run the compiled class:
```sh
java HelloWorld
```

---

## 3. JRE (Java Runtime Environment)

### What is JRE?
- JRE stands for Java Runtime Environment.
- It provides the libraries, JVM, and other components to run Java applications.
- JRE does **not** include development tools like compiler or debugger.

### Components
- **JVM**
- **Core Libraries**
- **Supporting Files**

### Example
- End users install JRE to run Java applications, but do not need JDK unless they are developing Java code.

---

## 4. Garbage Collector in Java

### What is Garbage Collection?
- Garbage Collection (GC) is the process of automatically freeing memory by deleting objects that are no longer reachable in a program.
- Managed by JVM, it helps prevent memory leaks and optimizes memory usage.

### How Garbage Collection Works
- JVM periodically checks for objects that are no longer referenced and removes them from memory.
- The process is automatic, but can be influenced by the programmer (e.g., by calling `System.gc()`).

### Types of Garbage Collectors (Java 8+)
- **Serial GC:** Single-threaded, suitable for small applications.
- **Parallel GC:** Multi-threaded, default for many JVMs.
- **CMS (Concurrent Mark Sweep) GC:** Low pause time, deprecated in Java 9+.
- **G1 GC:** Designed for large heap, predictable pause times.
- **ZGC, Shenandoah:** Low-latency, scalable collectors (Java 11+).

### Example: How GC Works
```java
public class GCDemo {
    public static void main(String[] args) {
        GCDemo obj = new GCDemo();
        obj = null; // Eligible for GC
        System.gc(); // Suggests JVM to run GC
        System.out.println("Requested garbage collection");
    }
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object is being garbage collected");
    }
}
```
- Note: `finalize()` is deprecated in Java 9+, use `Cleaner` or other mechanisms for resource cleanup.

### Monitoring and Tuning GC
- Use JVM options to select and tune GC:
    - `-XX:+UseG1GC` (use G1 GC)
    - `-XX:+PrintGCDetails` (print GC logs)
    - `-Xms` and `-Xmx` (set heap size)
- Use tools like VisualVM, JConsole, or Java Flight Recorder for monitoring.

---

## 5. Differences Table

| Feature         | JVM                | JDK                | JRE                | Garbage Collector |
|-----------------|--------------------|--------------------|--------------------|------------------|
| Purpose         | Runs Java bytecode | Develop Java apps  | Runs Java apps     | Manages memory   |
| Contains        | Interpreter, GC    | JRE + tools        | JVM + libraries    | JVM component    |
| User            | Developer/User     | Developer          | End User           | JVM internals    |
| Example         | `java HelloWorld`  | `javac HelloWorld` | Run .jar file      | Automatic        |

---

## 6. Advanced Topics

### 6.1. JVM Tuning
- Adjust heap size: `-Xms512m -Xmx2g`
- Select GC algorithm: `-XX:+UseG1GC`, `-XX:+UseParallelGC`, etc.
- Enable GC logging: `-XX:+PrintGCDetails`

### 6.2. Class Loading
- JVM loads classes on demand using the class loader subsystem.
- Custom class loaders can be implemented for advanced use cases.

### 6.3. Just-In-Time (JIT) Compilation
- JVM uses JIT compiler to convert bytecode to native machine code for performance.

### 6.4. Escape Analysis
- JVM optimizes object allocation and synchronization using escape analysis.

### 6.5. Garbage Collector Tuning
- Use JVM flags to tune GC behavior for latency, throughput, and pause times.
- Example: `-XX:MaxGCPauseMillis=200` (target max GC pause time)

---

## 7. Interview Questions & Answers

**Q1: What is the difference between JVM, JRE, and JDK?**
- JVM runs Java bytecode, JRE provides runtime environment, JDK provides development tools.

**Q2: Can you run Java code without JDK?**
- Yes, you can run Java code with JRE, but you need JDK to compile it.

**Q3: How does garbage collection work in Java?**
- JVM automatically removes unreachable objects from memory.

**Q4: How can you suggest JVM to run garbage collection?**
- By calling `System.gc()`, but JVM may ignore the request.

**Q5: What is the role of JIT compiler in JVM?**
- Converts bytecode to native code for faster execution.

---

## 8. Practice Problems

**Problem 1:** Write a Java program to demonstrate object eligibility for garbage collection.
**Problem 2:** Show how to tune JVM heap size and select a garbage collector using JVM options.
**Problem 3:** Explain the output of a program using `finalize()` (deprecated) and suggest modern alternatives.

---

## 9. References
- [Java Platform Overview](https://docs.oracle.com/javase/specs/jls/se8/html/jls-1.html)
- [JVM Internals](https://docs.oracle.com/javase/specs/jvms/se8/html/index.html)
- [Java Garbage Collection Tuning Guide](https://docs.oracle.com/javase/8/docs/technotes/guides/vm/gctuning/index.html)
- [JDK Documentation](https://docs.oracle.com/javase/8/docs/)

---

This guide covers JVM, JDK, JRE, and Garbage Collector in Java from scratch to advanced, with examples, interview questions, and practice problems.

