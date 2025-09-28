# Packages, Import, and Access Modifiers in Java

This guide covers everything you need to know about packages, import statements, and access modifiers in Java, from basics to advanced topics, with clear examples.

---

## 1. Packages in Java

### What is a Package?
A package is a namespace that organizes a set of related classes and interfaces. Packages help avoid name conflicts and make code easier to maintain.

### Types of Packages
- **Built-in Packages:** Provided by Java (e.g., `java.util`, `java.io`).
- **User-defined Packages:** Created by developers.

### Declaring a Package
```java
package com.example.myapp;
public class MyClass {
    // class code
}
```

### Using Packages
- Classes in the same package can access each other directly.
- Classes in different packages require import statements.

### Package Naming Conventions
- Use your domain name in reverse (e.g., `com.example.project`).
- Use lowercase letters.

---

## 2. Import Statements

### What is an Import Statement?
Import statements allow you to use classes from other packages without specifying their full names.

### Syntax
```java
import java.util.List; // imports List class
import java.util.*;    // imports all classes in java.util
```

### Static Import
Allows you to import static members so you can use them without class qualification.
```java
import static java.lang.Math.*;
public class Test {
    public static void main(String[] args) {
        System.out.println(sqrt(16)); // no need to write Math.sqrt
    }
}
```

---

## 3. Access Modifiers

Access modifiers control the visibility of classes, methods, and variables.

### Types of Access Modifiers
| Modifier    | Class | Package | Subclass | World |
|-------------|-------|---------|----------|-------|
| public      | Yes   | Yes     | Yes      | Yes   |
| protected   | Yes   | Yes     | Yes      | No    |
| default     | Yes   | Yes     | No       | No    |
| private     | Yes   | No      | No       | No    |

- **public:** Accessible from anywhere.
- **protected:** Accessible within the same package and subclasses.
- **default (no modifier):** Accessible only within the same package.
- **private:** Accessible only within the same class.

### Example
```java
package com.example.demo;
public class AccessDemo {
    public int publicVar = 1;
    protected int protectedVar = 2;
    int defaultVar = 3; // package-private
    private int privateVar = 4;

    public void show() {
        System.out.println(publicVar);
        System.out.println(protectedVar);
        System.out.println(defaultVar);
        System.out.println(privateVar);
    }
}
```

---

## 4. Advanced Topics

### 4.1. Nested Packages
Packages can be nested for better organization.
```java
package com.example.project.module;
```

### 4.2. Access Modifiers with Inheritance
- **protected** members are accessible in subclasses, even if they are in different packages.
- **private** members are not accessible in subclasses.

### 4.3. Custom Package Creation and Usage
**Creating a package:**
```java
// File: com/example/util/Helper.java
package com.example.util;
public class Helper {
    public static void help() {
        System.out.println("Helping...");
    }
}
```
**Using the package:**
```java
import com.example.util.Helper;
public class Main {
    public static void main(String[] args) {
        Helper.help();
    }
}
```

### 4.4. Access Modifiers in Interfaces
- All members of an interface are implicitly public.
- You cannot use private or protected modifiers for interface methods.

### 4.5. Best Practices
- Use packages to organize code logically.
- Use the most restrictive access modifier possible.
- Avoid using default access unless necessary.
- Use static import sparingly to avoid confusion.

---

## 5. Interview Questions & Answers

**Q1: What is the difference between public, protected, default, and private access modifiers?**
- See the table above.

**Q2: Can you access a private member of a class from another class in the same package?**
- No, private members are only accessible within the same class.

**Q3: What happens if you do not specify an access modifier?**
- The member has package-private (default) access.

**Q4: Can you use protected access modifier for a class?**
- No, classes can only be public or default (package-private).

**Q5: What is the use of static import?**
- It allows you to use static members without class qualification.

---

## 6. Practice Problems

**Problem 1:** Create a package `com.practice.shapes` with a class `Circle` that has a private field `radius` and a public method to calculate area.

**Problem 2:** Demonstrate the use of all access modifiers in a single class and show which members are accessible from another class in the same package and from a subclass in a different package.

**Problem 3:** Use static import to simplify usage of `Math.max` and `Math.min` in a program.

---

## 7. References
- [Java Packages Documentation](https://docs.oracle.com/javase/tutorial/java/package/index.html)
- [Java Access Control](https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html)
- [Static Import](https://docs.oracle.com/javase/tutorial/java/package/usepkgs.html)

---

This guide covers packages, import statements, and access modifiers in Java from scratch to advanced, with examples and interview questions.

