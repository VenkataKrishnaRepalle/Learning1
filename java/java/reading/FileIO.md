# Java File I/O, Reading/Writing Files, Serialization

---

## 1. Introduction to File I/O in Java

File I/O (Input/Output) is a fundamental part of Java programming, allowing programs to read from and write to files, directories, and streams. Java provides several classes for file operations, ranging from simple text file reading/writing to advanced serialization and NIO (New I/O).

---

## 2. The File Class

The `File` class represents files and directories in Java. It does not provide methods for reading/writing file contents, but is used for file management (creation, deletion, metadata).

**Example:**
```java
File file = new File("example.txt");
if (file.exists()) {
    System.out.println("File exists");
    System.out.println("Absolute Path: " + file.getAbsolutePath());
    System.out.println("Is Directory: " + file.isDirectory());
    System.out.println("Size: " + file.length());
} else {
    file.createNewFile(); // Creates a new file
}
```

---

## 3. Reading Files

### FileReader & BufferedReader
`FileReader` reads character files. `BufferedReader` wraps a reader for efficient reading of lines.

**Example: Reading a text file line by line**
```java
try (BufferedReader br = new BufferedReader(new FileReader("example.txt"))) {
    String line;
    while ((line = br.readLine()) != null) {
        System.out.println(line);
    }
} catch (IOException e) {
    e.printStackTrace();
}
```

---

## 4. Writing Files

### FileWriter & BufferedWriter
`FileWriter` writes character files. `BufferedWriter` wraps a writer for efficient writing.

**Example: Writing to a text file**
```java
try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))) {
    bw.write("Hello, World!\n");
    bw.write("Java File I/O Example\n");
} catch (IOException e) {
    e.printStackTrace();
}
```

---

## 5. Try-with-Resources

Introduced in Java 7, try-with-resources automatically closes resources (like streams/readers/writers).

**Example:**
```java
try (BufferedReader br = new BufferedReader(new FileReader("example.txt"))) {
    // ...
} // br is automatically closed
```

---

## 6. Serialization

Serialization allows you to save and restore objects to/from files using `ObjectOutputStream` and `ObjectInputStream`.

**Example: Writing and Reading an Object**
```java
// Serializable class
class Person implements Serializable {
    private String name;
    private int age;
    // Constructors, getters, setters
}

// Writing object
try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ser"))) {
    Person p = new Person("Alice", 30);
    oos.writeObject(p);
} catch (IOException e) {
    e.printStackTrace();
}

// Reading object
try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ser"))) {
    Person p = (Person) ois.readObject();
    System.out.println(p.getName() + ", " + p.getAge());
} catch (IOException | ClassNotFoundException e) {
    e.printStackTrace();
}
```

---

## 7. Advanced: Java NIO (New I/O)

Java NIO (since Java 7) provides more powerful and flexible file operations.

**Example: Reading all lines from a file**
```java
import java.nio.file.*;
List<String> lines = Files.readAllLines(Paths.get("example.txt"));
for (String line : lines) {
    System.out.println(line);
}
```

**Example: Writing lines to a file**
```java
List<String> lines = Arrays.asList("Line 1", "Line 2");
Files.write(Paths.get("output.txt"), lines);
```

**Example: Listing files in a directory**
```java
try (DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get("."))) {
    for (Path entry : stream) {
        System.out.println(entry.getFileName());
    }
}
```

---

## 8. Common Pitfalls & Best Practices
- Always close streams/readers/writers (use try-with-resources)
- Handle exceptions properly
- Use buffering for efficiency
- Prefer NIO for modern applications
- Be careful with file paths (absolute vs relative)
- Serialization: All classes must implement `Serializable`

---

## 9. Summary
- Java provides multiple ways to read/write files: classic IO and NIO
- Use `File` for file management, `FileReader/FileWriter` for text, `BufferedReader/BufferedWriter` for efficiency
- Serialization allows saving/restoring objects
- NIO is recommended for advanced file operations

---

## 10. References
- [Java File I/O (Official)](https://docs.oracle.com/javase/tutorial/essential/io/)
- [Java NIO (Official)](https://docs.oracle.com/javase/tutorial/essential/io/fileio.html)
- [Effective Java, Joshua Bloch]

