# SPRING BOOT INTERVIEW CHEAT SHEET - Q&A FORMAT
## Based on Dan Vega's Crash Course Tutorial
## Ready for Your Next Interview!

---

## 🎯 FUNDAMENTAL CONCEPTS (Must Know!)

### Q1: What is Spring Boot and why use it?

**ANSWER:**
Spring Boot is a framework built on top of Spring Framework that simplifies the development of production-ready applications. It provides three key benefits:

1. **STARTERS:** Pre-packaged dependency bundles (like spring-boot-starter-web)
2. **AUTO-CONFIGURATION:** Automatically configures beans based on classpath
3. **PRODUCTION-READY FEATURES:** Built-in monitoring via Actuator, health checks, etc.

**Example:** With plain Spring, you need to configure DataSource, EntityManager, etc. With Spring Boot, just add spring-boot-starter-data-jpa - everything auto-configured!

**Why use it?** Reduces boilerplate configuration by 80%, gets you to production faster, follows industry best practices out of the box.

---

### Q2: Explain Inversion of Control (IoC) with example

**ANSWER:**
IoC means the framework controls object creation instead of the developer.

**Traditional way (You control):**
```java
EmailService service = new EmailService();  // You create object
```

**IoC way (Spring controls):**
```java
@Component
public class EmailService { }  // Spring creates and manages object
```

**Benefits:**
- Loose coupling: Objects don't depend on concrete implementations
- Easy testing: Can mock dependencies easily
- Centralized management: All objects in Application Context

**Real example:** UserController needs EmailService. Instead of UserController creating it, Spring creates EmailService and injects it into UserController.

---

### Q3: What is Dependency Injection? Types of DI?

**ANSWER:**
DI is a design pattern where dependencies are provided (injected) by framework instead of the class creating them.

**Three types:**

**1. CONSTRUCTOR INJECTION (Recommended ⭐):**
```java
@Service
public class UserService {
    private final EmailService emailService;

    public UserService(EmailService emailService) {
        this.emailService = emailService;
    }
}
```
Why best? Immutable (final), required dependencies explicit, easy to test.

**2. SETTER INJECTION:**
```java
@Autowired
public void setEmailService(EmailService service) { ... }
```

**3. FIELD INJECTION (Avoid in production):**
```java
@Autowired
private EmailService emailService;
```
Why avoid? Can't use final, harder to test, dependencies hidden.

**Modern Spring Boot:** If class has ONE constructor, @Autowired is optional!

---

### Q4: What is a Spring Bean? Bean scopes?

**ANSWER:**
Bean = Java object managed by Spring IoC container.

**Created by:**
1. Stereotype annotations: @Component, @Service, @Repository, @Controller
2. @Bean annotation in @Configuration class
3. Auto-configuration

**Bean Scopes:**
- **SINGLETON (default):** One instance per Spring container, shared everywhere
- **PROTOTYPE:** New instance every time bean is requested
- **REQUEST:** One instance per HTTP request (web apps)
- **SESSION:** One instance per HTTP session (web apps)
- **APPLICATION:** One instance per ServletContext

**Example:**
```java
@Service  // This is a bean with singleton scope by default
public class EmailService { }
```
Spring creates ONE EmailService instance and reuses it everywhere.

---

### Q5: Difference between @Component, @Service, @Repository, @Controller?

**ANSWER:**
All are stereotype annotations that mark a class as a Spring bean. Functionally, they're the same - they all create Spring beans. The difference is semantic:

- **@Component** → Generic bean, use when class doesn't fit other categories
- **@Service** → Business logic layer (service classes)
- **@Repository** → Data access layer (DAO, database operations). Also provides exception translation for persistence errors
- **@Controller** → Web layer, handles HTTP requests (returns views)
- **@RestController** → @Controller + @ResponseBody (returns JSON/XML)

**Best Practice:** Use specific annotations (@Service, @Repository) instead of generic @Component because it makes code more readable and maintainable.

**Example:**
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> { }

@Service
public class UserService {
    private final UserRepository userRepository;
    // Business logic here
}

@RestController
public class UserController {
    private final UserService userService;
    // REST endpoints here
}
```

---

## 🚀 REST API QUESTIONS

### Q6: Design a RESTful CRUD API for User management

**ANSWER:**
```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET all users → GET /api/users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAll();
    }

    // GET user by ID → GET /api/users/1
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.findById(id)
            .orElseThrow(() -> new UserNotFoundException(id));
    }

    // CREATE user → POST /api/users
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)  // Returns 201
    public User createUser(@Valid @RequestBody User user) {
        return userService.save(user);
    }

    // UPDATE user → PUT /api/users/1
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, 
                          @Valid @RequestBody User user) {
        return userService.update(id, user);
    }

    // DELETE user → DELETE /api/users/1
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)  // Returns 204
    public void deleteUser(@PathVariable Long id) {
        userService.delete(id);
    }
}
```

**Key points:**
- @RestController returns JSON automatically
- @PathVariable extracts ID from URL
- @RequestBody converts JSON to User object
- @Valid triggers bean validation
- Proper HTTP status codes (201 Created, 204 No Content)

---

### Q7: @Controller vs @RestController?

**ANSWER:**

**@Controller:**
- Used for traditional MVC applications
- Methods return view names (HTML pages)
- Need @ResponseBody on each method to return data

```java
@Controller
public class WebController {
    @GetMapping("/home")
    public String home() {
        return "home";  // Returns home.html view
    }
}
```

**@RestController:**
- Combination of @Controller + @ResponseBody
- Used for REST APIs
- Methods automatically return data as JSON/XML
- No need for @ResponseBody on each method

```java
@RestController
public class UserController {
    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.findAll();  // Automatically returns JSON
    }
}
```

**When to use what?**
- Building REST API → Use @RestController
- Building web app with HTML views → Use @Controller

---

### Q8: @PathVariable vs @RequestParam?

**ANSWER:**

**@PathVariable** - Extracts values FROM URL PATH (required by default):
```java
// URL: /api/users/123
@GetMapping("/users/{id}")
public User getUser(@PathVariable Long id) { }
// id = 123
```
**Used for:** Resource identifiers (IDs), required parts of URL

**@RequestParam** - Extracts QUERY PARAMETERS (optional by default):
```java
// URL: /api/users?age=25&city=Delhi
@GetMapping("/users")
public List<User> getUsers(@RequestParam Integer age,
                           @RequestParam String city) { }
// age = 25, city = "Delhi"
```
**Used for:** Filters, search criteria, pagination, optional parameters

**Can combine both:**
```java
// URL: /api/users/123/orders?status=pending
@GetMapping("/users/{userId}/orders")
public List<Order> getOrders(@PathVariable Long userId,
                             @RequestParam String status) { }
```

---

## 💾 DATABASE & JPA QUESTIONS

### Q9: What is Spring Data JPA? How does it work?

**ANSWER:**
Spring Data JPA is a layer on top of JPA (Java Persistence API) that simplifies database operations. You don't write SQL or DAO implementation - just define interface and Spring provides implementation!

**How it works:**

**1. ENTITY (Data model):**
```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
}
```

**2. REPOSITORY (Data access):**
```java
public interface UserRepository extends JpaRepository<User, Long> {
    // That's it! Spring provides implementation automatically
}
```

**You get FREE methods:**
- save(user)
- findAll()
- findById(id)
- delete(user)
- count()
- existsById(id)

**3. CUSTOM QUERIES (Optional):**
```java
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring creates query from method name!
    List<User> findByEmail(String email);
    List<User> findByNameContaining(String keyword);

    // Or write custom query
    @Query("SELECT u FROM User u WHERE u.age > :age")
    List<User> findUsersOlderThan(@Param("age") int age);
}
```

**Benefits:**
- Write 90% less code
- No SQL errors (type-safe)
- Database agnostic (same code works for MySQL, PostgreSQL, Oracle)
- Built-in pagination and sorting

---

### Q10: @Entity, @Id, @GeneratedValue explained

**ANSWER:**

**@Entity:**
- Marks class as JPA entity (mapped to database table)
- Table name = class name by default (or use @Table(name="..."))

**@Id:**
- Marks field as primary key
- Required for every @Entity class

**@GeneratedValue:**
- Specifies how primary key is generated
- Strategies:
  * **IDENTITY:** Database auto-increment (MySQL, PostgreSQL)
  * **SEQUENCE:** Database sequence (Oracle, PostgreSQL)
  * **TABLE:** Separate table for ID generation
  * **AUTO:** Let JPA choose strategy

**Example:**
```java
@Entity
@Table(name = "users")  // Table name in database
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Primary key, auto-incremented

    @Column(nullable = false, unique = true)
    private String email;  // NOT NULL, UNIQUE constraint

    @Column(length = 100)
    private String name;  // VARCHAR(100)

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

**This maps to SQL:**
```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(100),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
```

---

## ⚙️ CONFIGURATION & ADVANCED QUESTIONS

### Q11: What is Spring Boot Auto-configuration?

**ANSWER:**
Auto-configuration is Spring Boot's ability to automatically configure beans based on:
1. Classes on classpath
2. Beans already defined
3. Properties set

**Example:** Add H2 database dependency
```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
</dependency>
```

**Spring Boot automatically configures:**
- DataSource bean (database connection)
- JdbcTemplate bean (for database queries)
- H2 console (at /h2-console)
- Transaction manager

**You write ZERO configuration code!**

**How to check what's auto-configured?**
```bash
./mvnw spring-boot:run --debug
```

Or check Actuator endpoint: `/actuator/conditions`

**Can disable auto-config:**
```java
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
```

---

### Q12: What are Profiles? When to use them?

**ANSWER:**
Profiles allow environment-specific configurations (dev, test, prod).

**Setup:**

**1. Create multiple properties files:**
- application.properties (default, always loaded)
- application-dev.properties (dev environment)
- application-prod.properties (production environment)

**Example - application-dev.properties:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mydb
logging.level.root=DEBUG
```

**Example - application-prod.properties:**
```properties
spring.datasource.url=jdbc:mysql://prod-server:3306/mydb
logging.level.root=ERROR
```

**2. Activate profile:**
```properties
# In application.properties
spring.profiles.active=dev

# Or command line
java -jar app.jar --spring.profiles.active=prod

# Or environment variable
SPRING_PROFILES_ACTIVE=dev
```

**3. Profile-specific beans:**
```java
@Configuration
@Profile("dev")
public class DevConfig {
    @Bean
    public DataSource dataSource() {
        // H2 in-memory database for dev
    }
}

@Configuration
@Profile("prod")
public class ProdConfig {
    @Bean
    public DataSource dataSource() {
        // MySQL for production
    }
}
```

**Use cases:**
- Different databases for dev/prod
- Different logging levels
- Enable/disable features per environment
- Different API keys/secrets

---

### Q13: What is Spring Boot Actuator?

**ANSWER:**
Actuator provides production-ready features for monitoring and managing your application.

**Add dependency:**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
```

**Key endpoints:**
- `/actuator/health` → Is app running? Database connected?
- `/actuator/metrics` → Memory usage, CPU, HTTP requests
- `/actuator/beans` → All beans in application context
- `/actuator/env` → Environment properties
- `/actuator/info` → Application info
- `/actuator/mappings` → All REST endpoints

**Enable all endpoints:**
```properties
# application.properties
management.endpoints.web.exposure.include=*
```

**Custom health indicator:**
```java
@Component
public class CustomHealthIndicator implements HealthIndicator {
    @Override
    public Health health() {
        // Check external service
        if (externalServiceRunning()) {
            return Health.up().build();
        }
        return Health.down()
            .withDetail("reason", "Service unavailable")
            .build();
    }
}
```

**Spring Boot 3 focus:** Observability (logging + metrics + tracing)

---

## 🎯 BEHAVIORAL & SCENARIO QUESTIONS

### Q14: How would you handle exceptions in Spring Boot REST API?

**ANSWER:**
Use @ControllerAdvice for global exception handling:

```java
// 1. Custom exception
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super("User not found with id: " + id);
    }
}

// 2. Global exception handler
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUserNotFound(UserNotFoundException ex) {
        return new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );
        return new ErrorResponse(400, "Validation failed", errors);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleGeneric(Exception ex) {
        return new ErrorResponse(500, "Internal server error", null);
    }
}

// 3. Error response model
public class ErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timestamp;
    private Map<String, String> details;
}
```

**Benefits:**
- Centralized error handling
- Consistent error responses
- Clean controller code
- Proper HTTP status codes

---

### Q15: How would you implement pagination and sorting?

**ANSWER:**
Spring Data JPA provides built-in pagination and sorting:

```java
// 1. Repository - Change return type
public interface UserRepository extends JpaRepository<User, Long> {
    // Now supports pagination
}

// 2. Controller - Use Pageable
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    // GET /api/users?page=0&size=10&sort=name,asc
    @GetMapping
    public Page<User> getUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    // Custom query with pagination
    @GetMapping("/search")
    public Page<User> searchUsers(@RequestParam String keyword,
                                   Pageable pageable) {
        return userRepository.findByNameContaining(keyword, pageable);
    }
}

// 3. Repository method with Pageable
public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findByNameContaining(String keyword, Pageable pageable);
}
```

**Response format:**
```json
{
  "content": [ {user1}, {user2}, ... ],
  "pageable": { "pageNumber": 0, "pageSize": 10 },
  "totalElements": 100,
  "totalPages": 10,
  "last": false
}
```

**URL examples:**
- `/api/users?page=0&size=10`
- `/api/users?page=1&size=20&sort=name,asc`
- `/api/users?page=0&size=10&sort=age,desc&sort=name,asc`

---

## 📚 Resources

- **Video Tutorial:** https://www.youtube.com/watch?v=UgX5lgv4uVM
- **GitHub Repo:** https://github.com/danvega/content-calendar
- **Spring Initializr:** https://start.spring.io
- **Spring Boot Docs:** https://docs.spring.io/spring-boot/docs/current/reference/

---

**💡 Pro Tip:** Practice explaining these concepts out loud using the analogies. Interviewers love when candidates can explain complex topics in simple terms!
