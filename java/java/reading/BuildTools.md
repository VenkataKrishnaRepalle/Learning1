# Build Tools in Java: Maven & Gradle (From Scratch to Advanced)

---

## Table of Contents
1. [Introduction to Build Tools](#introduction-to-build-tools)
2. [Why Use Build Tools?](#why-use-build-tools)
3. [Maven](#maven)
    - [Project Structure](#project-structure-maven)
    - [pom.xml Explained](#pomxml-explained)
    - [Dependencies](#dependencies-maven)
    - [Plugins](#plugins-maven)
    - [Build Lifecycle](#build-lifecycle-maven)
    - [Profiles](#profiles-maven)
    - [Common Maven Commands](#common-maven-commands)
    - [Example: Simple Maven Project](#example-simple-maven-project)
4. [Gradle](#gradle)
    - [Project Structure](#project-structure-gradle)
    - [build.gradle Explained](#buildgradle-explained)
    - [Dependencies](#dependencies-gradle)
    - [Plugins](#plugins-gradle)
    - [Build Lifecycle](#build-lifecycle-gradle)
    - [Tasks](#tasks-gradle)
    - [Common Gradle Commands](#common-gradle-commands)
    - [Example: Simple Gradle Project](#example-simple-gradle-project)
5. [Maven vs Gradle](#maven-vs-gradle)
6. [Advanced Topics](#advanced-topics)
    - [Custom Plugins](#custom-plugins)
    - [Multi-module Projects](#multi-module-projects)
    - [Integration with CI/CD](#integration-with-cicd)
    - [Dependency Management Best Practices](#dependency-management-best-practices)
7. [Top Interview Questions & Answers (Product Companies & FAANG/MAANG)](#top-interview-questions--answers-product-companies--faangmaang)

---

## Introduction to Build Tools
Build tools automate the process of compiling, testing, packaging, and deploying code. They manage dependencies, plugins, and project structure, making development efficient and reproducible.

---

## Why Use Build Tools?
- Automate repetitive tasks
- Manage dependencies
- Ensure consistent builds
- Integrate with CI/CD pipelines
- Support multi-module projects

---

## Maven

### Project Structure (Maven)
```
my-app/
|-- src/
|   |-- main/
|   |   |-- java/
|   |   |-- resources/
|   |-- test/
|       |-- java/
|       |-- resources/
|-- pom.xml
```

### pom.xml Explained
- XML file at project root
- Declares project info, dependencies, plugins, build settings

#### Minimal pom.xml Example
```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>my-app</artifactId>
    <version>1.0-SNAPSHOT</version>
    <dependencies>
        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>4.13.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.8.1</version>
                <configuration>
                    <source>1.8</source>
                    <target>1.8</target>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### Dependencies (Maven)
- Declared in `<dependencies>` block
- Managed automatically from Maven Central

### Plugins (Maven)
- Extend build capabilities (e.g., compiler, surefire for tests)
- Declared in `<plugins>` block

### Build Lifecycle (Maven)
- Phases: `validate`, `compile`, `test`, `package`, `verify`, `install`, `deploy`

### Profiles (Maven)
- Custom build configurations for different environments

### Common Maven Commands
- `mvn clean` – Remove target directory
- `mvn compile` – Compile source code
- `mvn test` – Run tests
- `mvn package` – Create JAR/WAR
- `mvn install` – Install to local repo

### Example: Simple Maven Project
```bash
mvn archetype:generate -DgroupId=com.example -DartifactId=my-app -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
```

---

## Gradle

### Project Structure (Gradle)
```
my-app/
|-- src/
|   |-- main/
|   |   |-- java/
|   |   |-- resources/
|   |-- test/
|       |-- java/
|       |-- resources/
|-- build.gradle
```

### build.gradle Explained
- Groovy/Kotlin DSL file at project root
- Declares plugins, dependencies, tasks

#### Minimal build.gradle Example
```groovy
plugins {
    id 'java'
}
group 'com.example'
version '1.0-SNAPSHOT'
repositories {
    mavenCentral()
}
dependencies {
    testImplementation 'junit:junit:4.13.2'
}
test {
    useJUnitPlatform()
}
```

### Dependencies (Gradle)
- Declared in `dependencies` block
- Managed automatically from Maven Central

### Plugins (Gradle)
- Extend build capabilities (e.g., java, application)
- Declared in `plugins` block

### Build Lifecycle (Gradle)
- Tasks: `clean`, `build`, `test`, `assemble`, `check`, `publish`

### Tasks (Gradle)
- Custom tasks can be defined in Groovy/Kotlin

### Common Gradle Commands
- `gradle clean` – Remove build directory
- `gradle build` – Build project
- `gradle test` – Run tests
- `gradle assemble` – Create JAR/WAR

### Example: Simple Gradle Project
```bash
gradle init --type java-application
```

---

## Maven vs Gradle
| Feature         | Maven                | Gradle                |
|-----------------|----------------------|-----------------------|
| Language        | XML (pom.xml)        | Groovy/Kotlin (DSL)   |
| Performance     | Slower (XML parsing) | Faster (incremental)  |
| Flexibility     | Convention-based     | Highly customizable   |
| Dependency Mgmt | Mature               | Mature                |
| Multi-module    | Supported            | Supported             |
| Plugins         | Many                 | Many                  |

---

## Advanced Topics

### Custom Plugins
- Write your own Maven/Gradle plugins for custom build logic

### Multi-module Projects
- Organize large codebases into modules/subprojects
- Parent POM (Maven), Settings.gradle (Gradle)

### Integration with CI/CD
- Use Jenkins, GitHub Actions, GitLab CI to automate builds
- Example: Add `mvn test` or `gradle test` in pipeline

### Dependency Management Best Practices
- Use version ranges carefully
- Avoid dependency conflicts
- Use BOM (Bill of Materials) for consistent versions

---

## Top Interview Questions & Answers (Product Companies & FAANG/MAANG)

### 1. What is the purpose of build tools like Maven and Gradle?
**Answer:** Automate compilation, testing, packaging, dependency management, and deployment.

### 2. How does Maven manage dependencies?
**Answer:** Through the `<dependencies>` block in pom.xml, fetching from Maven Central.

### 3. What is the difference between Maven and Gradle?
**Answer:** Maven uses XML, is convention-based; Gradle uses Groovy/Kotlin DSL, is more flexible and faster.

### 4. How do you add a plugin in Maven?
**Answer:** In the `<plugins>` section of pom.xml.

### 5. How do you define dependencies in Gradle?
**Answer:** In the `dependencies` block of build.gradle.

### 6. What is a multi-module project?
**Answer:** A project split into multiple modules/subprojects for better organization and scalability.

### 7. How do you run tests in Maven and Gradle?
**Answer:** `mvn test` for Maven, `gradle test` for Gradle.

### 8. How do you integrate Maven/Gradle with CI/CD?
**Answer:** Add build/test steps in CI pipeline (e.g., Jenkinsfile, GitHub Actions workflow).

### 9. What are Maven profiles?
**Answer:** Custom build configurations for different environments, defined in pom.xml.

### 10. How do you resolve dependency conflicts?
**Answer:** Use dependency management, exclude transitive dependencies, or use BOM.

---

**Happy Building!**

