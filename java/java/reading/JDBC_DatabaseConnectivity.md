# JDBC & Database Connectivity in Java: From Scratch to Advanced

---

## Table of Contents
1. [Introduction to JDBC](#introduction-to-jdbc)
2. [JDBC Architecture & Flow](#jdbc-architecture--flow)
3. [JDBC Driver](#jdbc-driver)
    - [Types of Drivers](#types-of-drivers)
    - [Loading a Driver](#loading-a-driver)
4. [Connection](#connection)
    - [Establishing a Connection](#establishing-a-connection)
    - [Closing a Connection](#closing-a-connection)
5. [Statement](#statement)
    - [Statement](#statement-1)
    - [PreparedStatement](#preparedstatement)
    - [CallableStatement](#callablestatement)
6. [ResultSet](#resultset)
    - [Reading Data](#reading-data)
    - [Navigating ResultSet](#navigating-resultset)
7. [Transactions](#transactions)
    - [Commit & Rollback](#commit--rollback)
    - [Savepoint](#savepoint)
    - [Auto-commit](#auto-commit)
8. [Exception Handling in JDBC](#exception-handling-in-jdbc)
9. [Batch Processing](#batch-processing)
10. [Advanced: Connection Pooling](#advanced-connection-pooling)
11. [Best Practices & Common Pitfalls](#best-practices--common-pitfalls)
12. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to JDBC
JDBC (Java Database Connectivity) is an API that enables Java applications to interact with databases. It provides methods to connect, execute queries, and retrieve results from relational databases.

**Why JDBC?**
- Platform-independent database access
- Standardized API for all major databases

---

## JDBC Architecture & Flow
1. Load the JDBC driver
2. Establish a connection
3. Create a statement
4. Execute SQL queries
5. Process the results
6. Close resources

![JDBC Flow](https://docs.oracle.com/javase/tutorial/jdbc/basics/images/jdbc-arch.gif)

---

## JDBC Driver
A JDBC driver is a software component that enables Java applications to interact with a database.

### Types of Drivers
1. **Type 1 (JDBC-ODBC Bridge):** Deprecated, not recommended.
2. **Type 2 (Native-API):** Uses native code, platform-dependent.
3. **Type 3 (Network Protocol):** Translates JDBC calls to a DBMS-independent network protocol.
4. **Type 4 (Thin Driver):** Pure Java, communicates directly with the database. Most commonly used.

### Loading a Driver
```java
Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL example
```

---

## Connection
### Establishing a Connection
```java
String url = "jdbc:mysql://localhost:3306/testdb";
String user = "root";
String password = "password";
Connection conn = DriverManager.getConnection(url, user, password);
```

### Closing a Connection
```java
conn.close();
```

---

## Statement
### Statement
Used for executing simple SQL queries.
```java
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM users");
```

### PreparedStatement
Used for parameterized queries, prevents SQL injection.
```java
String sql = "SELECT * FROM users WHERE id = ?";
PreparedStatement pstmt = conn.prepareStatement(sql);
pstmt.setInt(1, 1);
ResultSet rs = pstmt.executeQuery();
```

### CallableStatement
Used for executing stored procedures.
```java
CallableStatement cstmt = conn.prepareCall("{call getUser(?)}");
cstmt.setInt(1, 1);
ResultSet rs = cstmt.executeQuery();
```

---

## ResultSet
### Reading Data
```java
while (rs.next()) {
    int id = rs.getInt("id");
    String name = rs.getString("name");
    System.out.println(id + ", " + name);
}
```

### Navigating ResultSet
```java
rs.first(); // Moves to first row
rs.last();  // Moves to last row
rs.previous(); // Moves to previous row
```

---

## Transactions
### Commit & Rollback
```java
conn.setAutoCommit(false);
try {
    // ...execute SQL statements...
    conn.commit();
} catch (SQLException e) {
    conn.rollback();
}
```

### Savepoint
```java
Savepoint sp = conn.setSavepoint();
// ...execute SQL...
conn.rollback(sp); // Rollback to savepoint
```

### Auto-commit
```java
conn.setAutoCommit(true); // Default
```

---

## Exception Handling in JDBC
Always handle SQL exceptions to avoid resource leaks.
```java
try {
    // ...JDBC code...
} catch (SQLException e) {
    e.printStackTrace();
} finally {
    if (conn != null) conn.close();
}
```

---

## Batch Processing
Execute multiple SQL statements in a batch for efficiency.
```java
String sql = "INSERT INTO users (name) VALUES (?)";
PreparedStatement pstmt = conn.prepareStatement(sql);
for (String name : names) {
    pstmt.setString(1, name);
    pstmt.addBatch();
}
pstmt.executeBatch();
```

---

## Advanced: Connection Pooling
Connection pooling improves performance by reusing database connections.

**Example using HikariCP:**
```java
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

HikariConfig config = new HikariConfig();
config.setJdbcUrl("jdbc:mysql://localhost:3306/testdb");
config.setUsername("root");
config.setPassword("password");
HikariDataSource ds = new HikariDataSource(config);
Connection conn = ds.getConnection();
```

---

## Best Practices & Common Pitfalls
- Always close resources (`Connection`, `Statement`, `ResultSet`) in `finally` blocks or use try-with-resources.
- Use `PreparedStatement` to prevent SQL injection.
- Avoid hardcoding credentials; use environment variables or config files.
- Use connection pooling for scalable applications.
- Handle exceptions properly.
- Minimize transaction scope for better performance.
- Avoid using deprecated drivers (Type 1).

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is JDBC and why is it used?
**Answer:** JDBC (Java Database Connectivity) is an API that allows Java applications to interact with relational databases. It provides a standard interface for connecting to databases, executing SQL queries, and processing results, making database access platform-independent.

### 2. Explain the different types of JDBC drivers.
**Answer:**
- **Type 1 (JDBC-ODBC Bridge):** Uses ODBC driver, deprecated.
- **Type 2 (Native-API):** Uses native code, platform-dependent.
- **Type 3 (Network Protocol):** Translates JDBC calls to a DBMS-independent protocol.
- **Type 4 (Thin Driver):** Pure Java, communicates directly with the database, most commonly used.

### 3. How do you establish a connection to a database in Java?
**Answer:** Use `DriverManager.getConnection(url, user, password)` after loading the driver class. Example:
```java
Class.forName("com.mysql.cj.jdbc.Driver");
Connection conn = DriverManager.getConnection(url, user, password);
```

### 4. What is the difference between Statement, PreparedStatement, and CallableStatement?
**Answer:**
- **Statement:** Executes simple SQL queries without parameters.
- **PreparedStatement:** Executes parameterized queries, prevents SQL injection, better performance for repeated queries.
- **CallableStatement:** Executes stored procedures in the database.

### 5. How do you prevent SQL injection in JDBC?
**Answer:** Use `PreparedStatement` to set parameters instead of concatenating user input into SQL queries.

### 6. What is a ResultSet and how do you navigate it?
**Answer:** `ResultSet` is an object that holds data retrieved from a database. You can navigate using methods like `next()`, `previous()`, `first()`, `last()`, and access data using getters like `getInt()`, `getString()`.

### 7. How do you handle transactions in JDBC?
**Answer:** Disable auto-commit, use `commit()` to save changes, and `rollback()` to revert changes in case of errors.
```java
conn.setAutoCommit(false);
try {
    // ...execute SQL...
    conn.commit();
} catch (SQLException e) {
    conn.rollback();
}
```

### 8. What is batch processing and why is it useful?
**Answer:** Batch processing allows executing multiple SQL statements together, reducing network calls and improving performance. Use `addBatch()` and `executeBatch()` with `Statement` or `PreparedStatement`.

### 9. How does connection pooling work and why is it important?
**Answer:** Connection pooling maintains a pool of database connections for reuse, reducing the overhead of creating new connections and improving application performance and scalability.

### 10. What are common pitfalls in JDBC programming?
**Answer:**
- Not closing resources (Connection, Statement, ResultSet)
- Hardcoding credentials
- Not using PreparedStatement for user input
- Ignoring transaction management
- Not handling exceptions properly

### 11. How do you handle exceptions and resource management in JDBC?
**Answer:** Use try-with-resources or close resources in a finally block. Always catch and handle `SQLException`.
```java
try (Connection conn = DriverManager.getConnection(...)) {
    // ...JDBC code...
} catch (SQLException e) {
    e.printStackTrace();
}
```

### 12. How do you call a stored procedure using JDBC?
**Answer:** Use `CallableStatement`.
```java
CallableStatement cstmt = conn.prepareCall("{call procedureName(?)}");
cstmt.setInt(1, value);
ResultSet rs = cstmt.executeQuery();
```

### 13. What is auto-commit mode and when should you disable it?
**Answer:** Auto-commit mode automatically commits every SQL statement. Disable it when you need to group multiple statements into a single transaction for atomicity.

### 14. How do you implement savepoints in JDBC?
**Answer:** Use `conn.setSavepoint()` to create a savepoint and `conn.rollback(savepoint)` to roll back to it.

### 15. How do you optimize JDBC performance in large-scale applications?
**Answer:**
- Use connection pooling
- Use batch processing for bulk operations
- Minimize transaction scope
- Use efficient SQL queries and proper indexing
- Avoid unnecessary data retrieval

---

**Happy Learning!**
