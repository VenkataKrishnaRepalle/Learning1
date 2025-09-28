# Spring Boot Complete Guide

## Introduction to Spring Boot

### What is Spring Boot?
Spring Boot is an open-source Java-based framework used to create stand-alone, production-grade Spring applications with minimal configuration. It simplifies the process of building and deploying Spring applications by providing defaults for code and configuration.

### Features
- **Auto-configuration:** Automatically configures your application based on the dependencies present.
- **Standalone:** No need for external web servers; embedded servers like Tomcat, Jetty, or Undertow are supported.
- **Production-ready:** Includes metrics, health checks, and externalized configuration.
- **Opinionated Defaults:** Sensible defaults for application setup.
- **No Code Generation:** Uses convention over configuration.

### Advantages
- Rapid development and deployment.
- Reduces boilerplate code.
- Easy integration with Spring ecosystem.
- Simplifies dependency management.
- Microservice-ready.

### Setup
#### Prerequisites
- Java (JDK 8+)
- Maven or Gradle

#### Creating a Spring Boot Project
- **Using Spring Initializr:**
  - Visit [https://start.spring.io/](https://start.spring.io/)
  - Select project type (Maven/Gradle), language (Java), and Spring Boot version.
  - Add dependencies (e.g., Spring Web, Spring Data JPA).
  - Download and extract the project.

- **Manual Setup:**
  - Create a Maven/Gradle project.
  - Add Spring Boot dependencies in `pom.xml` or `build.gradle`.

---

## Spring Boot Basics

### Project Structure
A typical Spring Boot project structure:
```
my-spring-boot-app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/demo/
│   │   │       └── DemoApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │       └── templates/
│   └── test/
│       └── java/
│           └── com/example/demo/
├── pom.xml
```
- `src/main/java`: Application source code.
- `src/main/resources`: Configuration and static files.
- `src/test/java`: Test code.
- `pom.xml` or `build.gradle`: Dependency management.

### Maven/Gradle
- **Maven:** Uses `pom.xml` for dependencies.
- **Gradle:** Uses `build.gradle` for dependencies.

Example Maven dependency:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

---

## Creating First App

### @SpringBootApplication & Main Method
The entry point of a Spring Boot application is a class annotated with `@SpringBootApplication`.

```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

- `@SpringBootApplication` combines `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`.
- `SpringApplication.run()` starts the application.

### Example REST Controller
```java
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }
}
```

---

## Application Properties

### application.properties / application.yml
Spring Boot uses `application.properties` or `application.yml` for configuration.

**application.properties**
```
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/mydb
```

**application.yml**
```yaml
server:
  port: 8081
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/mydb
```

### Profiles
Profiles allow you to define different configurations for different environments (dev, test, prod).

**application-dev.properties**
```
spring.datasource.url=jdbc:h2:mem:devdb
```

Activate a profile:
- Via command line: `--spring.profiles.active=dev`
- In properties: `spring.profiles.active=dev`

---

## Dependency Injection

Spring Boot uses Dependency Injection (DI) to manage object creation and wiring.

### Stereotype Annotations
- `@Component`: Generic bean.
- `@Service`: Service layer bean.
- `@Repository`: Data access layer bean.
- `@Controller`: Web controller bean.

### @Autowired
Injects dependencies automatically.

```java
@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
```

## @Autowired in Depth

### What is @Autowired?
- `@Autowired` is a Spring annotation used for automatic dependency injection.
- It tells Spring to resolve and inject collaborating beans into your class.
- Can be applied to constructors, fields, or setter methods.

### How Does @Autowired Work Internally?
1. **Component Scanning:**
   - Spring scans classes annotated with stereotypes (`@Component`, `@Service`, etc.) and registers them as beans.
2. **Dependency Resolution:**
   - When Spring creates a bean, it looks for `@Autowired` annotations.
   - It tries to find a matching bean in the application context by type.
   - If multiple beans of the same type exist, use `@Qualifier` to specify which one to inject.
3. **Injection Points:**
   - **Constructor Injection:** Preferred for mandatory dependencies.
     ```java
     @Service
     public class UserService {
         private final UserRepository userRepository;
         @Autowired
         public UserService(UserRepository userRepository) {
             this.userRepository = userRepository;
         }
     }
     ```
   - **Field Injection:**
     ```java
     @Autowired
     private UserRepository userRepository;
     ```
   - **Setter Injection:**
     ```java
     private UserRepository userRepository;
     @Autowired
     public void setUserRepository(UserRepository userRepository) {
         this.userRepository = userRepository;
     }
     ```
4. **Lifecycle:**
   - During bean creation, Spring resolves dependencies and injects them before initialization.
   - If no matching bean is found, an exception is thrown (unless `required=false` is set).

### Advanced Features
- **Optional Injection:**
  ```java
  @Autowired(required = false)
  private EmailService emailService;
  ```
- **Qualifier:**
  ```java
  @Autowired
  @Qualifier("emailServiceImpl")
  private EmailService emailService;
  ```
- **Primary Bean:**
  - Use `@Primary` on a bean to make it the default when multiple candidates exist.

### Internal Mechanism
- Spring uses reflection to inspect classes for `@Autowired`.
- The `AutowiredAnnotationBeanPostProcessor` is responsible for processing `@Autowired` annotations.
- It matches beans by type, injects dependencies, and handles lifecycle events.

### Example
```java
@Component
public class EmailValidator {
    public boolean isValid(String email) {
        return email.contains("@");
    }
}

@Service
public class UserService {
    private final EmailValidator emailValidator;
    @Autowired
    public UserService(EmailValidator emailValidator) {
        this.emailValidator = emailValidator;
    }
    // ...
}
```

### Bean Lifecycle
- **Instantiation**: Bean is created.
- **Populate Properties**: Dependencies injected.
- **Initialization**: Custom init methods.
- **Destruction**: Custom destroy methods.

### Scopes
- `singleton` (default): One instance per Spring context.
- `prototype`: New instance every request.
- `request`, `session`, `application`: Web-specific scopes.

```java
@Component
@Scope("prototype")
public class MyBean { }
```

### Qualifiers
Used to resolve ambiguity when multiple beans of the same type exist.

```java
@Autowired
@Qualifier("beanA")
private MyBean myBean;
```

---

## @Component vs @Service in Spring Boot

### @Component
- `@Component` is a generic stereotype annotation for any Spring-managed bean.
- It marks a Java class as a bean so that Spring's component scanning mechanism can detect and register it in the application context.
- Used for classes that do not fit into more specific roles (service, repository, controller).
- Example:
  ```java
  @Component
  public class EmailValidator {
      public boolean isValid(String email) {
          // validation logic
          return email.contains("@");
      }
  }
  ```

### @Service
- `@Service` is a specialization of `@Component`.
- Indicates that the class holds business logic or service layer functionality.
- Semantically, it is used for service classes, making the code more readable and maintainable.
- May be used by Spring for additional processing (e.g., exception translation in some cases).
- Example:
  ```java
  @Service
  public class UserService {
      public void registerUser(String email) {
          // business logic for user registration
      }
  }
  ```

### Key Differences
| Aspect         | @Component                | @Service                  |
|----------------|--------------------------|---------------------------|
| Purpose        | Generic bean             | Service/business logic    |
| Semantics      | Any Spring bean          | Service layer bean        |
| Processing     | No extra processing      | May have extra semantics  |
| Usage          | Utility/helper classes   | Service classes           |

- Both are detected during component scanning and registered as beans.
- `@Service` is preferred for service layer classes for clarity and future extensibility.

### Example Usage Together
```java
@Component
public class EmailValidator {
    public boolean isValid(String email) {
        return email.contains("@");
    }
}

@Service
public class UserService {
    private final EmailValidator emailValidator;

    @Autowired
    public UserService(EmailValidator emailValidator) {
        this.emailValidator = emailValidator;
    }

    public void registerUser(String email) {
        if (emailValidator.isValid(email)) {
            // register user
        }
    }
}
```

---

## How Does a Spring Boot Application Start?

Here are the steps from start to end for launching a Spring Boot application:

### 1. Project Setup
- Create a new Spring Boot project using Spring Initializr, Maven, or Gradle.
- Add required dependencies (e.g., spring-boot-starter-web) in your build file.

### 2. Main Class Definition
- Define a main class annotated with `@SpringBootApplication`.
- Example:
  ```java
  @SpringBootApplication
  public class DemoApplication {
      public static void main(String[] args) {
          SpringApplication.run(DemoApplication.class, args);
      }
  }
  ```

### 3. Running the Application
- Run the main method using your IDE, or via command line:
  - Maven: `mvn spring-boot:run`
  - Gradle: `gradle bootRun`
  - Jar: `java -jar target/app.jar`

### 4. SpringApplication.run() Process
- Spring Boot starts the SpringApplication.
- It performs:
  - **Bootstrap:** Creates the Spring ApplicationContext (IoC container).
  - **Component Scan:** Scans for beans annotated with `@Component`, `@Service`, `@Repository`, `@Controller`, etc.
  - **Auto-Configuration:** Applies configuration based on dependencies and environment.
  - **External Configuration:** Loads settings from `application.properties`/`application.yml`, environment variables, and command-line arguments.

### 5. Embedded Server Startup
- If web dependencies are present, Spring Boot starts an embedded server (Tomcat, Jetty, or Undertow).
- The server listens on the configured port (default: 8080).

### 6. Bean Initialization
- Beans are instantiated and dependencies injected (`@Autowired`).
- Bean lifecycle methods (init, destroy) are called if defined.

### 7. Application Ready
- The application is now running and ready to serve requests.
- REST endpoints, services, and other beans are available.
- You can access endpoints (e.g., http://localhost:8080/hello).

### 8. Graceful Shutdown
- When you stop the application, Spring gracefully shuts down the context and embedded server.

---

## Advanced Example: Full CRUD REST API

```java
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // ... other CRUD methods ...
}
```

---

## Spring MVC

### Key Annotations
- `@Controller`: Marks a class as a Spring MVC controller.
- `@RestController`: Combines `@Controller` and `@ResponseBody` for REST APIs.
- `@RequestMapping`: Maps HTTP requests to handler methods.
- `@GetMapping`, `@PostMapping`: Specialized shortcuts for GET and POST requests.

### Request/Response Handling
- Controllers handle HTTP requests and return responses (views or data).
- Example:
  ```java
  @RestController
  @RequestMapping("/api")
  public class HelloController {
      @GetMapping("/hello")
      public String hello(@RequestParam String name) {
          return "Hello, " + name;
      }
      @GetMapping("/user/{id}")
      public User getUser(@PathVariable Long id) {
          // fetch user by id
      }
      @PostMapping("/user")
      public User createUser(@RequestBody User user) {
          // create user
      }
  }
  ```
- **Path Variables**: Extracted from URL (`@PathVariable`).
- **Request Params**: Extracted from query string (`@RequestParam`).

---

## Data Access

### Spring Data JPA
- Simplifies data access with repositories and entities.
- **Repositories**: Interfaces extending `JpaRepository` for CRUD and query methods.
- **Entities**: Classes annotated with `@Entity` representing database tables.
- Example:
  ```java
  @Entity
  public class User {
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;
      private String name;
      // getters/setters
  }

  public interface UserRepository extends JpaRepository<User, Long> {
      List<User> findByName(String name);
  }
  ```
- Supports H2, MySQL, Postgres, etc.

---

## Validation

### Bean Validation
- Use annotations like `@Valid`, `@NotNull`, `@Size` for automatic validation.
- Example:
  ```java
  public class User {
      @NotNull
      private String name;
      @Size(min = 6)
      private String password;
  }

  @PostMapping("/user")
  public ResponseEntity<?> createUser(@Valid @RequestBody User user, BindingResult result) {
      if (result.hasErrors()) {
          // handle errors
      }
      // save user
  }
  ```
- **Custom Validators**: Implement `ConstraintValidator` for custom logic.

---

## Exception Handling

### Global and Local Exception Handling
- Use `@ControllerAdvice` for global exception handling.
- Use `@ExceptionHandler` for specific exceptions.
- Example:
  ```java
  @ControllerAdvice
  public class GlobalExceptionHandler {
      @ExceptionHandler(UserNotFoundException.class)
      public ResponseEntity<String> handleUserNotFound(UserNotFoundException ex) {
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
      }
  }
  ```

---

## Configuration

### Custom Beans & Profiles
- Use `@Configuration` to define configuration classes.
- Use `@Bean` to declare beans.
- Use external config files (`application.properties`, `application.yml`).
- Use profiles for environment-specific configs.
- Example:
  ```java
  @Configuration
  public class AppConfig {
      @Bean
      public ModelMapper modelMapper() {
          return new ModelMapper();
      }
  }
  ```
- Activate profiles: `spring.profiles.active=dev`

---

## Logging

### Logging Frameworks
- Use SLF4J as a facade, with Logback or Log4j2 as implementations.
- Configure logging in `application.properties` or `logback.xml`.
- Example:
  ```java
  @Slf4j
  @Service
  public class UserService {
      public void registerUser(String name) {
          log.info("Registering user: {}", name);
      }
  }
  ```
- Set logging levels: `logging.level.org.springframework=DEBUG`

---

## Testing

### Unit, Integration, and Web Layer Testing
- Use JUnit for unit tests.
- Use Mockito for mocking dependencies.
- Use `@SpringBootTest` for integration tests.
- Use MockMvc for web layer testing.
- Example:
  ```java
  @SpringBootTest
  public class UserServiceTest {
      @Autowired
      private UserService userService;
      @Test
      void testRegisterUser() {
          userService.registerUser("test");
      }
  }

  @WebMvcTest(UserController.class)
  public class UserControllerTest {
      @Autowired
      private MockMvc mockMvc;
      @Test
      void testGetUser() throws Exception {
          mockMvc.perform(get("/user/1"))
              .andExpect(status().isOk());
      }
  }
  ```

---

## Security

### Spring Security Overview
- Provides authentication, authorization, and protection against common attacks.
- Supports form login, JWT, OAuth2, and custom authentication.

#### Authentication & Authorization
- **Authentication**: Verifies user identity.
- **Authorization**: Controls access to resources based on roles.
- Example:
  ```java
  @Configuration
  @EnableWebSecurity
  public class SecurityConfig extends WebSecurityConfigurerAdapter {
      @Override
      protected void configure(HttpSecurity http) throws Exception {
          http.authorizeRequests()
              .antMatchers("/admin/**").hasRole("ADMIN")
              .anyRequest().authenticated()
              .and().formLogin();
      }
  }
  ```
- **UserDetailsService**: Loads user-specific data.
- **Password Encoding**: Use `BCryptPasswordEncoder` for secure password storage.
- **JWT & OAuth2**: For stateless authentication and third-party login.

---

## REST API

### HATEOAS, Versioning, Pagination, Filtering
- **HATEOAS**: Hypermedia-driven REST APIs using Spring HATEOAS.
- **Versioning**: Use URI, header, or parameter for API versioning.
- **Pagination & Filtering**: Use `Pageable` and query params for large datasets.
- Example:
  ```java
  @GetMapping("/users")
  public Page<User> getUsers(Pageable pageable) {
      return userRepository.findAll(pageable);
  }
  ```
- **Best Practices**: Use proper status codes, error handling, DTOs.
- **OpenAPI/Swagger**: Document APIs with `springdoc-openapi` or `Swagger`.

---

## Actuator & Monitoring

### Spring Boot Actuator
- Provides endpoints for health, metrics, info, and more.
- Example:
  ```properties
  management.endpoints.web.exposure.include=health,info,metrics
  ```
- **Custom Endpoints**: Create with `@Endpoint`.
- **Integration**: Export metrics to Prometheus, visualize with Grafana.

---

## Caching

### Spring Caching: Methods and Usage

Spring provides a powerful caching abstraction that can be enabled with annotations and configured to use various cache providers (e.g., ConcurrentMap, EhCache, Redis).

### Common Caching Annotations
- `@EnableCaching`: Enables Spring's annotation-driven cache management.
- `@Cacheable`: Marks a method whose result should be cached.
- `@CachePut`: Updates (refreshes) the cache with the method result.
- `@CacheEvict`: Removes entries from the cache.
- `@Caching`: Combines multiple cache annotations on a single method.
- `@CacheConfig`: Shares common cache configuration at the class level.

### Example Usage
```java
@Configuration
@EnableCaching
public class CacheConfig {
    // Configure cache manager if needed
}

@Service
@CacheConfig(cacheNames = {"users"})
public class UserService {
    @Cacheable(key = "#id")
    public User getUser(Long id) {
        // Fetch user from DB
    }

    @CachePut(key = "#user.id")
    public User updateUser(User user) {
        // Update user in DB
    }

    @CacheEvict(key = "#id")
    public void deleteUser(Long id) {
        // Delete user from DB
    }

    @Caching(
        cacheable = {@Cacheable(key = "#email")},
        evict = {@CacheEvict(key = "#id")}
    )
    public User findAndEvict(Long id, String email) {
        // Custom logic
    }
}
```

### Use Cases
- **Performance Optimization**: Reduce database or API calls by caching frequently accessed data.
- **Session Management**: Store user sessions or tokens in cache.
- **Distributed Caching**: Use Redis or Hazelcast for scalable, distributed cache.
- **Cache Expiry**: Configure TTL (time-to-live) for cache entries to keep data fresh.

### Advanced Features
- **Custom Key Generation**: Implement `KeyGenerator` for complex cache keys.
- **Conditional Caching**: Use `condition` and `unless` attributes in annotations.
  ```java
  @Cacheable(key = "#id", condition = "#id > 10", unless = "#result == null")
  public User getUser(Long id) { ... }
  ```
- **Cache Manager**: Customize cache manager for different providers.
  ```java
  @Bean
  public CacheManager cacheManager() {
      return new ConcurrentMapCacheManager("users", "products");
  }
  ```

---

## Messaging

### Event-Driven & Scheduling
- Integrate RabbitMQ, Kafka, JMS for async messaging.
- Use `@Async` for async methods, `@Scheduled` for scheduled tasks.
- Example:
  ```java
  @Async
  public void sendEmail(String to) { ... }
  @Scheduled(cron = "0 0 * * * ?")
  public void cleanup() { ... }
  ```

---

## Microservices

### Spring Cloud Ecosystem
- **Config Server**: Centralized configuration management.
- **Eureka**: Service discovery.
- **Feign**: Declarative REST client.
- **Gateway**: API gateway for routing and filtering.
- **Circuit Breaker**: Resilience with Hystrix/Resilience4j.
- Example:
  ```java
  @FeignClient(name = "user-service")
  public interface UserClient {
      @GetMapping("/users/{id}")
      User getUser(@PathVariable Long id);
  }
  ```
- **Distributed Systems**: Scalability, fault tolerance.

---

## Docker & Deployment

### Containerization & Cloud
- **Dockerizing Spring Boot**: Create Dockerfile, build image.
- **Kubernetes**: Deploy with manifests, Helm charts.
- **CI/CD**: Automate build, test, deploy pipelines.
- Example Dockerfile:
  ```dockerfile
  FROM openjdk:17-jdk
  COPY target/app.jar app.jar
  ENTRYPOINT ["java", "-jar", "app.jar"]
  ```
- **Cloud Deployment**: Deploy to AWS, Azure, GCP.

---

## Advanced Topics

### Modern Spring Boot Features
- **Custom Starters**: Create reusable starter dependencies.
- **AOP**: Aspect-Oriented Programming for cross-cutting concerns.
- **Reactive Programming (WebFlux)**: Non-blocking, event-driven APIs.
- **GraphQL**: Flexible queries for APIs.
- **Native Images (GraalVM)**: Compile to native executables for fast startup.
- Example AOP:
  ```java
  @Aspect
  @Component
  public class LoggingAspect {
      @Before("execution(* com.example..*(..))")
      public void logBefore(JoinPoint joinPoint) {
          // log method call
      }
  }
  ```
- **Performance & Modern APIs**: Use reactive, event-driven, and advanced features for scalable apps.

---

## Aspect-Oriented Programming (AOP) in Spring

### What is AOP?
Aspect-Oriented Programming (AOP) is a programming paradigm that allows you to separate cross-cutting concerns (logic that affects multiple parts of an application) from the main business logic. In Spring, AOP is used to modularize concerns like logging, security, transactions, and error handling.

### Key Concepts
- **Aspect**: A module that encapsulates a cross-cutting concern (e.g., logging, security).
- **Advice**: Action taken by an aspect at a particular join point (e.g., before, after, around method execution).
- **Join Point**: A point during execution (e.g., method call) where advice can be applied.
- **Pointcut**: An expression that matches join points (e.g., all methods in a package).
- **Weaving**: The process of applying aspects to the target object (at compile, load, or runtime).

### Types of Advice in Spring AOP
- **@Before**: Runs before the method execution.
- **@After**: Runs after the method execution (regardless of outcome).
- **@AfterReturning**: Runs after the method returns successfully.
- **@AfterThrowing**: Runs if the method throws an exception.
- **@Around**: Runs before and after the method execution (can control method execution).

### Example: Logging Aspect
```java
@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.example.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("Before: " + joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "execution(* com.example.service.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        System.out.println("After Returning: " + joinPoint.getSignature().getName() + " Result: " + result);
    }

    @AfterThrowing(pointcut = "execution(* com.example.service.*.*(..))", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        System.out.println("Exception in: " + joinPoint.getSignature().getName() + " Exception: " + ex);
    }

    @Around("execution(* com.example.service.*.*(..))")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("Around Before: " + pjp.getSignature().getName());
        Object result = pjp.proceed();
        System.out.println("Around After: " + pjp.getSignature().getName());
        return result;
    }
}
```

### Use Cases for AOP
- **Logging**: Automatically log method calls, parameters, and results.
- **Security**: Check user permissions before method execution.
- **Transaction Management**: Start/commit/rollback transactions around business logic.
- **Performance Monitoring**: Measure execution time of methods.
- **Error Handling**: Centralize exception handling logic.
- **Auditing**: Track changes and access to sensitive data.

### How to Enable AOP in Spring
- Add `spring-boot-starter-aop` to your dependencies.
- Annotate aspects with `@Aspect` and register them as beans (`@Component`).

### Summary Table: Advice Types
| Advice Type      | Annotation         | When It Runs                |
|------------------|-------------------|-----------------------------|
| Before           | @Before            | Before method execution     |
| After            | @After             | After method execution      |
| After Returning  | @AfterReturning    | After successful return     |
| After Throwing   | @AfterThrowing     | On exception thrown         |
| Around           | @Around            | Before & after execution    |

