# Exception Handling in Java
- Exception handling is a crucial aspect of Java programming that allows developers to manage errors and exceptional conditions gracefully. Java provides a robust mechanism for handling exceptions through the use of `try`, `catch`, `finally`, `throw`, and `throws` keywords. This guide will cover the basics of exception handling in Java, along with code examples.

## Types of Exceptions
1. **Checked Exceptions**: These are exceptions that are checked at compile-time. They must be either caught or declared in the method signature using the `throws` keyword. Examples include `IOException`, `SQLException`, etc.
2. **Unchecked Exceptions**: These are exceptions that occur at runtime and are not checked at compile-time. They include `RuntimeException` and its subclasses, such as `NullPointerException`, `ArrayIndexOutOfBoundsException`, etc.
3. **Errors**: These are serious issues that are not meant to be caught by applications, such as `OutOfMemoryError` or `StackOverflowError`.

## Exception Handling Keywords
- `try`: The code that might throw an exception is placed inside a `try` block.
- `catch`: This block is used to handle the exception thrown by the `try` block
- `finally`: This block is optional and will always execute after the `try` and `catch` blocks, regardless of whether an exception was thrown or not.
- `throw`: This keyword is used to explicitly throw an exception.
- `throws`: This keyword is used in method signatures to declare that a method can throw exceptions.

## FAANG/MAANG Interview Questions on Exception Handling

### 1. What is the difference between checked and unchecked exceptions in Java?
**Explanation:**
- **Checked exceptions** are checked at compile-time. The compiler ensures that these exceptions are either caught or declared in the method signature using `throws`. Examples: `IOException`, `SQLException`.
- **Unchecked exceptions** are not checked at compile-time. They are subclasses of `RuntimeException` and usually indicate programming errors. Examples: `NullPointerException`, `ArrayIndexOutOfBoundsException`.

**Example:**
```java
// Checked Exception Example
import java.io.*;
public class CheckedExample {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("file.txt"); // may throw IOException
        } catch (IOException e) {
            System.out.println("File not found");
        }
    }
}

// Unchecked Exception Example
public class UncheckedExample {
    public static void main(String[] args) {
        int[] arr = new int[2];
        System.out.println(arr[5]); // throws ArrayIndexOutOfBoundsException
    }
}
```

---

### 2. What is the purpose of the finally block? Will it always execute?
**Explanation:**
- The `finally` block is used to execute important code such as resource cleanup, regardless of whether an exception is thrown or caught.
- It will always execute except in cases like `System.exit()` or a fatal JVM error.

**Example:**
```java
public class FinallyExample {
    public static void main(String[] args) {
        try {
            int data = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception caught");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
// Output:
// Exception caught
// Finally block executed
```

---

### 3. Can you create your own custom exception in Java? How?
**Explanation:**
- Yes, by extending the `Exception` class (for checked exceptions) or `RuntimeException` (for unchecked exceptions).

**Example:**
```java
class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}
public class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            throw new MyException("Custom exception occurred");
        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

---

### 4. What is the difference between throw and throws?
**Explanation:**
- `throw` is used to explicitly throw an exception from a method or block of code.
- `throws` is used in the method signature to declare that a method can throw one or more exceptions.

**Example:**
```java
public class ThrowThrowsDemo {
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Not eligible");
        }
        System.out.println("Eligible");
    }
    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

---

### 5. What happens if an exception is not caught?
**Explanation:**
- If an exception is not caught, it propagates up the call stack. If it remains uncaught, the JVM terminates the program and prints a stack trace.

**Example:**
```java
public class UncaughtExceptionDemo {
    public static void main(String[] args) {
        int a = 5 / 0; // ArithmeticException not caught
        System.out.println("This line will not execute");
    }
}
// Output:
// Exception in thread "main" java.lang.ArithmeticException: / by zero
//    at UncaughtExceptionDemo.main(UncaughtExceptionDemo.java:3)
```

---

### 6. Can a finally block itself throw an exception?
**Explanation:**
- Yes, if an exception occurs in the finally block, it can override any exception thrown in the try or catch block.

**Example:**
```java
public class FinallyThrowsDemo {
    public static void main(String[] args) {
        try {
            throw new RuntimeException("Try");
        } finally {
            throw new RuntimeException("Finally");
        }
    }
}
// Output: Exception from finally block is thrown
```

---

### 7. What is exception chaining?
**Explanation:**
- Exception chaining allows you to associate one exception with another using the constructor of Throwable. This helps preserve the original cause of an exception.

**Example:**
```java
public class ExceptionChainingDemo {
    public static void main(String[] args) {
        try {
            try {
                throw new NullPointerException("Root cause");
            } catch (NullPointerException e) {
                throw new Exception("Wrapper exception", e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

---

### 8. What is the difference between final, finally, and finalize?
**Explanation:**
- `final`: Keyword used to declare constants, prevent method overriding, and inheritance.
- `finally`: Block used for cleanup code in exception handling.
- `finalize()`: Method called by garbage collector before object is destroyed (deprecated in Java 9+).

**Example:**
```java
final class FinalClass {}
class FinalizeDemo {
    protected void finalize() throws Throwable {
        System.out.println("finalize called");
    }
}
```

---

### 9. How do you handle multiple exceptions in a single catch block (multi-catch)?
**Explanation:**
- From Java 7, you can catch multiple exception types in a single catch block using the pipe `|` operator.

**Example:**
```java
public class MultiCatchDemo {
    public static void main(String[] args) {
        try {
            int[] arr = new int[2];
            System.out.println(arr[5]);
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }
    }
}
```

---

### 10. What are best practices for exception handling in Java?
**Explanation:**
- Catch only those exceptions you can handle.
- Use specific exceptions instead of generic ones.
- Always clean up resources in the finally block or use try-with-resources.
- Do not suppress or ignore exceptions.
- Log exceptions with meaningful messages.

---

## Best Practice Example: Comprehensive Exception Handling in Java

```java
import java.io.*;

// Custom checked exception
class InvalidFileFormatException extends Exception {
    public InvalidFileFormatException(String message) {
        super(message);
    }
}

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        try {
            readFile("test.txt");
            int result = divide(10, 0); // Will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (InvalidFileFormatException | IOException e) {
            System.err.println("File error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.err.println("Math error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("General error: " + e.getMessage());
        } finally {
            System.out.println("Cleanup resources in finally block.");
        }
    }

    // Checked exception and throws declaration
    static void readFile(String filename) throws IOException, InvalidFileFormatException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine();
            if (line == null || !line.startsWith("VALID")) {
                throw new InvalidFileFormatException("File format is invalid");
            }
            System.out.println("File read successfully.");
        }
    }

    // Unchecked exception
    static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}
```

**Key points demonstrated:**
- Custom checked exception (`InvalidFileFormatException`)
- Checked and unchecked exceptions
- Multi-catch block
- Try-with-resources for automatic resource cleanup
- Use of `finally` for guaranteed cleanup
- Specific exception handling and meaningful error messages

This example is suitable for interviews and real-world Java development.

---

### 11. What happens if you use multiple catch blocks with parent and child exceptions?
**Explanation:**
- If you place the parent exception (e.g., `Exception`) before the child (e.g., `ArithmeticException`), the child catch block becomes unreachable and the code will not compile.
- You must always place the child exception catch block before the parent exception catch block.

**Example 1: Parent before child (compilation error)**
```java
public class ParentBeforeChildCatch {
    public static void main(String[] args) {
        try {
            int a = 10 / 0;
        } catch (Exception e) { // Parent
            System.out.println("Caught Exception");
        } catch (ArithmeticException e) { // Child
            System.out.println("Caught ArithmeticException");
        }
    }
}
// Compilation error: 'catch' block for ArithmeticException is unreachable
```

**Example 2: Child before parent (works correctly)**
```java
public class ChildBeforeParentCatch {
    public static void main(String[] args) {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) { // Child
            System.out.println("Caught ArithmeticException");
        } catch (Exception e) { // Parent
            System.out.println("Caught Exception");
        }
    }
}
// Output: Caught ArithmeticException
```

**Key point:**
- Always catch more specific (child) exceptions before more general (parent) exceptions.
- Placing the parent first will make the child catch block unreachable and cause a compilation error.
