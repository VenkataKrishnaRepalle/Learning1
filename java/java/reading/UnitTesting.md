# Unit Testing in Java: JUnit & TestNG (From Scratch to Advanced)

---

## Table of Contents
1. [Introduction to Unit Testing](#introduction-to-unit-testing)
2. [Why Unit Testing?](#why-unit-testing)
3. [JUnit](#junit)
    - [Writing Your First Test](#writing-your-first-test)
    - [Assertions](#assertions)
    - [Test Lifecycle](#test-lifecycle)
    - [Parameterized Tests](#parameterized-tests)
    - [Mocking with Mockito](#mocking-with-mockito)
    - [Best Practices](#best-practices)
4. [TestNG](#testng)
    - [Writing Your First Test](#writing-your-first-test-testng)
    - [Annotations](#annotations)
    - [Data Providers](#data-providers)
    - [Test Configuration](#test-configuration)
    - [Parallel Testing](#parallel-testing)
    - [JUnit vs TestNG](#junit-vs-testng)
5. [Running Tests](#running-tests)
    - [IDE](#ide)
    - [Command Line](#command-line)
    - [Maven/Gradle](#maven-gradle)
6. [Advanced Topics](#advanced-topics)
    - [Code Coverage](#code-coverage)
    - [Continuous Integration](#continuous-integration)
    - [Test Doubles](#test-doubles)
    - [Integration with Build Tools](#integration-with-build-tools)
7. [Real-world Examples](#real-world-examples)
8. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Unit Testing
Unit testing is a software testing method where individual units/components of a software are tested in isolation. The goal is to validate that each unit of the software performs as expected.

---

## Why Unit Testing?
- Ensures code correctness
- Facilitates refactoring
- Simplifies integration
- Improves code quality
- Enables continuous integration

---

## JUnit

### Writing Your First Test
```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void testAdd() {
        assertEquals(5, Calculator.add(2, 3));
    }
}
```

### Assertions
- `assertEquals(expected, actual)`
- `assertTrue(condition)`
- `assertFalse(condition)`
- `assertThrows(Exception.class, () -> {...})`

### Test Lifecycle
- `@BeforeEach`, `@AfterEach`
- `@BeforeAll`, `@AfterAll`

### Parameterized Tests
```java
@ParameterizedTest
@ValueSource(ints = {1, 2, 3})
void testIsPositive(int number) {
    assertTrue(number > 0);
}
```

### Mocking with Mockito
```java
@ExtendWith(MockitoExtension.class)
class ServiceTest {
    @Mock
    Repository repo;
    @Test
    void testService() {
        when(repo.getData()).thenReturn("mocked");
        // test logic
    }
}
```

### Best Practices
- Test one thing at a time
- Use meaningful names
- Keep tests independent
- Cover edge cases

---

## TestNG

### Writing Your First Test (TestNG)
```java
import org.testng.annotations.Test;

public class CalculatorTest {
    @Test
    public void testAdd() {
        assert 5 == Calculator.add(2, 3);
    }
}
```

### Annotations
- `@Test`, `@BeforeMethod`, `@AfterMethod`
- `@BeforeClass`, `@AfterClass`
- `@DataProvider`

### Data Providers
```java
@DataProvider(name = "numbers")
public Object[][] numbers() {
    return new Object[][] { {1, 2, 3}, {2, 3, 5} };
}

@Test(dataProvider = "numbers")
public void testAdd(int a, int b, int expected) {
    assert Calculator.add(a, b) == expected;
}
```

### Test Configuration
- Grouping tests
- Dependencies

### Parallel Testing
- `parallel="methods"` in XML config

### JUnit vs TestNG
- TestNG supports more advanced features (data providers, parallelism)
- JUnit is more widely adopted and integrated

---

## Running Tests

### IDE
- Right-click test class > Run

### Command Line
- JUnit: `mvn test`
- TestNG: `java -cp testng.jar org.testng.TestNG testng.xml`

### Maven/Gradle
- Add dependencies in `pom.xml` or `build.gradle`

---

## Advanced Topics

### Code Coverage
- Tools: JaCoCo, Cobertura
- Measure % of code exercised by tests

### Continuous Integration
- Jenkins, GitHub Actions, GitLab CI
- Automate test execution on every commit

### Test Doubles
- Mock, Stub, Fake, Spy

### Integration with Build Tools
- Maven Surefire Plugin
- Gradle Test Task

---

## Real-world Examples
- Testing REST APIs
- Testing database interactions (with H2, Mockito)
- Testing Spring Boot applications

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is unit testing and why is it important?
**Answer:** Unit testing validates individual components in isolation, ensuring correctness and facilitating refactoring.

### 2. How do you mock dependencies in JUnit?
**Answer:** Use Mockito to create mock objects and define behavior.

### 3. What is the difference between JUnit and TestNG?
**Answer:** TestNG offers advanced features like data providers and parallelism; JUnit is more widely adopted.

### 4. How do you run tests in Maven?
**Answer:** Use `mvn test` command.

### 5. What is code coverage and how do you measure it?
**Answer:** Code coverage is the % of code exercised by tests; tools like JaCoCo measure it.

### 6. How do you write parameterized tests in JUnit?
**Answer:** Use `@ParameterizedTest` and data sources like `@ValueSource`.

### 7. What are test doubles?
**Answer:** Objects that replace real dependencies in tests (mock, stub, fake, spy).

### 8. How do you test exceptions in JUnit?
**Answer:** Use `assertThrows(Exception.class, () -> {...})`.

### 9. How do you run tests in parallel in TestNG?
**Answer:** Configure parallel execution in `testng.xml`.

### 10. How do you integrate unit tests in CI/CD pipelines?
**Answer:** Use CI tools to automate test execution on every commit.

---

**Happy Testing!**

