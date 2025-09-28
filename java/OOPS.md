# OOPS Concepts in java

## What is OOPS?

OOPS stands for Object Oriented Programming System. It is a programming paradigm that uses "objects" to design software.
OOPS focuses on the concept of objects, which can contain data and methods to manipulate that data. The main goal of
OOPS is to increase the modularity and reusability of code.

## Four Main Principles of OOPS

1. **Encapsulation**: Encapsulation is the process of wrapping data (variables) and methods (functions) into a single
   unit called a class. It restricts direct access to some of an object's components, which can prevent the accidental
   modification of data. Access to the data is typically provided through public methods (getters and setters).
    - Example with getters and setters:
   ```java
   class Person {
       private String name; // private variable
         private int age; // private variable
         // public getter method
            public String getName() {
                return name;
            }
            // public setter method
            public void setName(String name) {
                this.name = name;
            }
            public int getAge() {
                return age;
            }
            public void setAge(int age) {
                this.age = age;
            }
    }
    ```
   - **Access Modifiers**: Access modifiers are keywords that set the accessibility of classes, methods, and variables. The four
     access modifiers in Java are:
     - `public`: The member is accessible from any other class.
     - `private`: The member is accessible only within its own class.
     - `protected`: The member is accessible within its own package and by subclasses.
     - (default) (no modifier): The member is accessible only within its own package.
     - Example:
       ```java
       class Person {
           public String name; // accessible from any class
           private int age; // accessible only within Person class
           protected String address; // accessible within package and subclasses
           String phone; // default access, accessible within package
           // public method to set age
           public void setAge(int age) {
               this.age = age;
           }
           // public method to get age
           public int getAge() {
               return age;
           }
       }
       public class Main {
           public static void main(String[] args) {
               Person person = new Person();
               person.name = "John"; // accessible
               person.setAge(30); // setting age using public method
               System.out.println("Name: " + person.name);
               System.out.println("Age: " + person.getAge()); // getting age using public method
               // person.age = 30; // Error: age is private
           }
       }
       ```
2. **Inheritance**: Inheritance is a mechanism where a new class (subclass or derived class) can inherit properties and
   behaviors (methods) from an existing class (superclass or base class). This promotes code reusability and establishes
   a hierarchical relationship between classes.
    - **Types:**
      - **Single Inheritance:** A class inherits from one superclass.
      - **Multilevel Inheritance:** A class inherits from a superclass, which in turn inherits from another superclass.
      - **Multiple Inheritance (using interfaces):** A class implements multiple interfaces.
      - **Hierarchical Inheritance:** Multiple classes inherit from a single superclass.
        - **Note:** Java does not support multiple inheritance (a class cannot inherit from more than one class) to avoid complexity and ambiguity.
        - However, multiple inheritance can be achieved using interfaces.
      - **Hybrid Inheritance:** A combination of two or more types of inheritance. (Achieved using interfaces in Java).
      
    - Example:
   ```java
   class Animal {
       void eat() {
           System.out.println("This animal eats food.");
       }
   }
   class Dog extends java.practice.method_overloading_overriding.Animal { // Dog inherits from Animal
       void bark() {
           System.out.println("The dog barks.");
       }
   }
   ```
   - **super and this Keyword in Inheritance:**
     - **super**: Refers to the immediate parent class object. Used to access parent class methods, variables, or constructors.
     - **this**: Refers to the current class object. Used to access current class methods, variables, or constructors.

     - **Example:**
    ```java
    class Animal {
        String name = "Animal";
        void display() {
            System.out.println("I am an Animal");
        }
    }
    
    class Dog extends java.practice.method_overloading_overriding.Animal {
        String name = "Dog";
        void display() {
            System.out.println("I am a Dog");
        }
        void printNames() {
            System.out.println(this.name);   // refers to Dog's name
            System.out.println(super.name);  // refers to Animal's name
        }
        void showBoth() {
            this.display();  // calls Dog's display()
            super.display(); // calls Animal's display()
        }
    }
    
    public class Main {
        public static void main(String[] args) {
            java.practice.method_overloading_overriding.Dog d = new java.practice.method_overloading_overriding.Dog();
            d.printNames(); // Output: Dog\nAnimal
            d.showBoth();  // Output: I am a Dog\nI am an Animal
        }
    }
    ```
   - Use `super` to access parent class members hidden by subclass members.
   - Use `this` to refer to the current object's members, especially when local variables shadow instance variables.

   - **Accessing private and protected members using `super` and `this`:**

     - **Private members:**
       - Private methods and variables of a class are not accessible outside that class, not even by subclasses. Therefore, you cannot access private members of a parent class using `super` or `this`.
       - Attempting to do so will result in a compile-time error.

     - **Protected members:**
       - Protected methods and variables can be accessed in subclasses using `super` (for parent class members) or `this` (for current class members).
       - Protected members are also accessible within the same package.

     **Example:**
     ```java
     class Parent {
         private int privateVar = 10;
         protected int protectedVar = 20;
         private void privateMethod() {
             System.out.println("Parent private method");
         }
         protected void protectedMethod() {
             System.out.println("Parent protected method");
         }
     }

     class Child extends Parent {
         void accessMembers() {
             // System.out.println(super.privateVar); // Error: privateVar is not accessible
             System.out.println(super.protectedVar); // OK: protectedVar is accessible

             // super.privateMethod(); // Error: privateMethod() is not accessible
             super.protectedMethod(); // OK: protectedMethod() is accessible
         }
     }

     public class Main {
         public static void main(String[] args) {
             Child c = new Child();
             c.accessMembers();
         }
     }
     ```
     - In the above example, attempts to access private members using `super` are commented out because they will cause compile-time errors. Protected members are accessible using `super` in the subclass.

3. **Polymorphism**: Polymorphism allows methods to do different things based on the object it is acting upon, even
   though they share the same name. There are two types of polymorphism in Java: compile-time (method overloading) and
   runtime (method overriding).
    - Example of method overriding (runtime polymorphism):
   ```java
   class Animal {
       void sound() {
           System.out.println("Animal makes a sound");
       }
   }
   class Cat extends java.practice.method_overloading_overriding.Animal {
       void sound() { // overriding the sound method
           System.out.println("Cat meows");
       }
   }
   class Dog extends java.practice.method_overloading_overriding.Animal {
       void sound() { // overriding the sound method
           System.out.println("Dog barks");
       }
   }
   ```
   - Example of method overloading (compile-time polymorphism):
   ```java
    class MathOperations {
        int add(int a, int b) { // method with 2 parameters
            return a + b;
        }
        int add(int a, int b, int c) { // overloaded method with 3 parameters
            return a + b + c;
        }
    }
    ```
4. **Abstraction**: Abstraction is the concept of hiding the complex implementation details and showing only the essential
   features of the object. In Java, abstraction can be achieved using abstract classes and interfaces.
    - Example of an abstract class:
    - **Concrete Class:** A concrete subclass in Java is a class that extends an abstract class or implements an interface and provides implementations for all abstract methods. Unlike abstract classes, concrete subclasses can be instantiated.
      - **Example:** Circle and Rectangle are concrete subclasses of the abstract class Shape.
   ```java
   abstract class Shape {
       abstract void draw(); // abstract method
   }
   class Circle extends java.practice.method_overloading_overriding.Shape { // concrete subclass
       void draw() { // providing implementation for the abstract method
           System.out.println("Drawing a Circle");
       }
   }
   class Rectangle extends java.practice.method_overloading_overriding.Shape {
       void draw() { // providing implementation for the abstract method
           System.out.println("Drawing a Rectangle");
       }
   }
   ```
    - Example of an interface:
   ```java
    interface Animal {
        void sound(); // abstract method
    }
    class Lion implements java.practice.method_overloading_overriding.Animal { // Concrete Class
        public void sound() { // providing implementation for the abstract method
            System.out.println("Lion roars");
        }
    }
    class Tiger implements java.practice.method_overloading_overriding.Animal {
        public void sound() { // providing implementation for the abstract method
            System.out.println("Tiger growls");
        }
    }
    ```
5. **Classes and Objects**: A class is a blueprint for creating objects. It defines the properties (attributes) and behaviors
   (methods) that the objects created from the class will have. An object is an instance of a class.
    - Example:
   ```java
   class Car {
       String color; // attribute
       String model; // attribute
       void drive() { // method
           System.out.println("The car is driving");
       }
   }
   public class Main {
       public static void main(String[] args) {
           java.practice.method_overloading_overriding.Car myCar = new java.practice.method_overloading_overriding.Car(); // creating an object of Car class
           myCar.color = "Red"; // setting attribute
           myCar.model = "Toyota"; // setting attribute
           myCar.drive(); // calling method
       }
   }
   ```
6. **Constructors**: A constructor is a special method that is called when an object of a class is created. It is used to
   initialize the object's attributes. Constructors have the same name as the class and do not have a return type.
    - Example:
   ```java
   class Car {
       String color; // attribute
       String model; // attribute
       // Constructor
       Car(String color, String model) {
           this.color = color;
           this.model = model;
       }
       void display() { // method
           System.out.println("Car model: " + model + ", Color: " + color);
       }
   }
   public class Main {
       public static void main(String[] args) {
           java.practice.method_overloading_overriding.Car myCar = new java.practice.method_overloading_overriding.Car("Red", "Toyota"); // creating an object of Car class using constructor
           myCar.display(); // calling method
       }
   }
   ```
## Additional Concepts

**Difference between Abstract class and interface:**

| Feature          | Abstract Class                                                    | Interface                                                      |
|------------------|-------------------------------------------------------------------|----------------------------------------------------------------|
| Inheritance      | A class can inherit only one abstract class (single inheritance). | A class can implement multiple interfaces (multiple inheritance). |
| Methods          | Can have both abstract and concrete methods.                      | Can have only abstract methods (until Java 8). From Java 8 onwards, can have default and static methods. |
| Variables        | Can have instance variables.                                      | Can have only static final variables (constants).              |
| Access Modifiers | Can have any access modifiers (public, private, protected).       | All methods are implicitly public; variables are public, static, and final. |
| Constructor      | Can have constructors.                                            | Cannot have constructors.                                      |
| Usage            | Used when classes share a common base and some implementation.    | Used to define a contract that multiple classes can implement. |

**Difference between Abstract, Concrete, Static, and Default Methods:**

| Method Type     | Definition                                                                                 | Example (Java)                                                                                 |
|-----------------|--------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------|
| Abstract        | Declared without implementation in abstract classes or interfaces. Must be overridden.     | `abstract void draw();`                                                                        |
| Concrete        | Has a complete implementation (method body).                                               | `void show() { System.out.println("Hello"); }`                                               |
| Static          | Belongs to the class, not instances. Can be called without creating an object.             | `static void print() { System.out.println("Static method"); }`                               |
| Default         | (Java 8+) Interface method with a default implementation. Can be overridden by implementer.| `default void log() { System.out.println("Default log"); }`                                  |

- **Abstract Method:** Only a method signature, no body. Used in abstract classes or interfaces. Subclasses must provide the implementation.
- **Concrete Method:** A regular method with a body (implementation). Can be called directly if accessible. From Java 8, Interfaces can have concrete methods using the default or static keyword.
- **Static Method:** Marked with `static` keyword. Belongs to the class, not to any object. Can be called using the class name.
- **Default Method:** Introduced in Java 8 for interfaces. Allows interfaces to have methods with a default implementation, so classes implementing the interface can use or override them.

**Difference between Concrete and Static Methods:**

| Aspect         | Concrete Method                                                      | Static Method                                                      |
|----------------|-----------------------------------------------------------------------|--------------------------------------------------------------------|
| Definition     | A regular method with a body (implementation) that belongs to objects.| A method marked with `static` keyword that belongs to the class, not objects. |
| Invocation     | Called on an instance (object) of the class.                         | Called on the class itself, not on an instance.                    |
| Access         | Can access instance variables and methods.                           | Can access only static variables and other static methods.          |
| Overriding     | Can be overridden in subclasses.                                     | Cannot be overridden, but can be hidden (method hiding).           |

**Example:**
```java
class Example {
    int value = 10;
    // Concrete method
    void show() {
        System.out.println("Value: " + value);
    }
    // Static method
    static void display() {
        System.out.println("Static method called");
    }
}

public class Main {
    public static void main(String[] args) {
        Example obj = new Example();
        obj.show();        // Calls concrete method
        Example.display(); // Calls static method
    }
}
```

**What happens when you override a default method in a class?**

When a class implements an interface and overrides a default method, the class's implementation takes precedence over the interface's default implementation. This allows the class to provide its own custom behavior. If needed, the class can still call the interface's default method using `InterfaceName.super.methodName()`.

**Example:**
```java
interface MyInterface {
    default void show() {
        System.out.println("Default implementation");
    }
}

class MyClass implements MyInterface {
    @Override
    public void show() {
        System.out.println("Overridden in MyClass");
        // Call the interface's default method
        MyInterface.super.show();
    }
}

public class Main {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.show(); // Output: Overridden in MyClass
                    //         Default implementation
    }
}
```

**Summary:**
- Overriding a default method in a class replaces the interface's default implementation with the class's version.
- The class can still access the interface's default method using `InterfaceName.super.methodName()` if needed.

## Additional OOPS Concepts and Advanced Interview Questions

### Other Important OOPS Concepts

- **Final Keyword:**
  - `final` can be used with variables (value cannot be changed), methods (cannot be overridden), and classes (cannot be subclassed).
  - Example:
    ```java
    final class Constants {
        final int MAX = 100;
    }
    ```

- **Instance vs Static Members:**
  - Instance members belong to objects; static members belong to the class.
  - Static blocks are executed once when the class is loaded.

- **Object Class:**
  - Every class in Java implicitly extends `Object`.
  - Common methods: `toString()`, `equals()`, `hashCode()`, `clone()`, `finalize()`.

- **Shallow vs Deep Copy:**
  - **Shallow Copy:** Copies the reference of objects. Changes to the referenced object affect both the original and the copy.
  - **Deep Copy:** Copies the actual object and all objects it references recursively. Changes to the deep-copied object do not affect the original.
  
  **Shallow Copy Example:**
  ```java
  class Address {
      String city;
      Address(String city) { this.city = city; }
  }
  class Person implements Cloneable {
      String name;
      Address address;
      Person(String name, Address address) {
          this.name = name;
          this.address = address;
      }
      protected Object clone() throws CloneNotSupportedException {
          return super.clone(); // shallow copy
      }
  }
  public class Main {
      public static void main(String[] args) throws CloneNotSupportedException {
          Address addr = new Address("Delhi");
          Person p1 = new Person("John", addr);
          Person p2 = (Person) p1.clone();
          p2.address.city = "Mumbai";
          System.out.println(p1.address.city); // Output: Mumbai (affected)
      }
  }
  ```

  **Deep Copy Example:**
  ```java
  class Address implements Cloneable {
      String city;
      Address(String city) { this.city = city; }
      protected Object clone() throws CloneNotSupportedException {
          return new Address(this.city);
      }
  }
  class Person implements Cloneable {
      String name;
      Address address;
      Person(String name, Address address) {
          this.name = name;
          this.address = address;
      }
      protected Object clone() throws CloneNotSupportedException {
          Person cloned = (Person) super.clone();
          cloned.address = (Address) address.clone(); // deep copy
          return cloned;
      }
  }
  public class Main {
      public static void main(String[] args) throws CloneNotSupportedException {
          Address addr = new Address("Delhi");
          Person p1 = new Person("John", addr);
          Person p2 = (Person) p1.clone();
          p2.address.city = "Mumbai";
          System.out.println(p1.address.city); // Output: Delhi (not affected)
      }
  }
  ```
- **Composition vs Inheritance:**
  - Prefer composition over inheritance for flexibility and maintainability.

- **Immutable Objects:**
  - Objects whose state cannot be changed after creation (e.g., `String`).

- **Design Patterns:**
  - Singleton, Factory, Builder, Observer, Strategy, etc.

---

## FAANG/MAANG OOPS Interview Questions with Solutions

### 1. What is the difference between composition and inheritance? Which is preferred and why?
**Solution:**
- **Inheritance** is an "is-a" relationship; **composition** is a "has-a" relationship.
- Prefer composition for flexibility, loose coupling, and easier code maintenance.

### 2. How does Java achieve polymorphism? Give examples.
**Solution:**
- Compile-time (method overloading) and runtime (method overriding) polymorphism.
- Example:
  ```java
   class Animal { 
    void sound() { 
        System.out.println("Animal"); 
    } 
  }
  class Dog extends java.practice.method_overloading_overriding.Animal {
    void sound() {
     System.out.println("Dog"); 
    } 
  }
  Animal a = new java.practice.method_overloading_overriding.Dog(); 
  a.sound(); // Output: Dog
  ```

### 3. What is the diamond problem? How does Java handle it?
**Solution:**
- Occurs in multiple inheritance when two superclasses have a method with the same signature.
- Java avoids it by not allowing multiple inheritance with classes; interfaces with default methods can cause ambiguity, resolved by overriding the method.

### 4. Explain the SOLID principles.
**Solution:**
- **S**ingle Responsibility, **O**pen/Closed, **L**iskov Substitution, **I**nterface Segregation, **D**ependency Inversion.
- Each principle is explained with a short example.

### 5. What is method hiding vs method overriding?
**Solution:**
- **Overriding:** Subclass provides a specific implementation for a method in the parent class (non-static).
- **Hiding:** Static methods with the same signature in subclass and superclass; method called depends on reference type.

### 6. How do you make a class immutable?
**Solution:**
- Declare class as `final`, all fields as `private final`, no setters, initialize fields via constructor, return copies of mutable objects.

### 7. What is the difference between equals() and == in Java?
**Solution:**
- `==` checks reference equality; `equals()` checks logical equality (can be overridden).

### 8. How does Java handle memory management and garbage collection?
**Solution:**
- Automatic garbage collection; unreachable objects are collected. `finalize()` can be overridden but is deprecated.

### 9. What is the use of the transient keyword?
**Solution:**
- Prevents fields from being serialized.

### 10. Can you explain access modifiers and their scope?
**Solution:**
- `public`, `private`, `protected`, and default (package-private) control visibility at class, package, and subclass levels.

---

## Coding Questions (with Solutions)

### 1. Reverse a String (without using library functions)
```java
public String reverse(String s) {
    char[] arr = s.toCharArray();
    int left = 0, right = arr.length - 1;
    while (left < right) {
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++; right--;
    }
    return new String(arr);
}
```

### 2. Find the first non-repeated character in a String
```java
public char firstNonRepeated(String s) {
    Map<Character, Integer> map = new LinkedHashMap<>();
    for (char c : s.toCharArray()) map.put(c, map.getOrDefault(c, 0) + 1);
    for (Map.Entry<Character, Integer> e : map.entrySet())
        if (e.getValue() == 1) return e.getKey();
    return '_';
}
```

### 3. Singleton Pattern Implementation
```java
class Singleton {
    private static final Singleton instance = new Singleton();
    private Singleton() {}
    public static Singleton getInstance() { return instance; }
}
```

### 4. Detect a cycle in a linked list
```java
class ListNode {
    int val; ListNode next;
    ListNode(int x) { val = x; }
}
boolean hasCycle(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;
    }
    return false;
}
```

### 5. Producer-Consumer Problem (using wait/notify)
```java
class PC {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 5;
    public synchronized void produce(int val) throws InterruptedException {
        while (queue.size() == CAPACITY) wait();
        queue.add(val);
        notifyAll();
    }
    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) wait();
        int val = queue.poll();
        notifyAll();
        return val;
    }
}
```

---

For more, practice LeetCode, GeeksforGeeks, and interviewbit OOPS and Java sections. Review design patterns, concurrency, and system design basics for FAANG/MAANG interviews.
