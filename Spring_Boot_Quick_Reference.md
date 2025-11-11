# SPRING BOOT QUICK REFERENCE SHEET - ONE PAGE
## Based on Dan Vega's Tutorial (Feb 2023)

---

## ⭐ TIER 1: INTERVIEW CRITICAL CONCEPTS

### 1. INVERSION OF CONTROL (IoC)
**Definition:** Spring creates and manages objects instead of you doing it manually  
**Key Point:** Control of object creation is "inverted" from developer to framework  
**Analogy:** Like a cupboard storing all your objects - ask and Spring gives it to you

### 2. APPLICATION CONTEXT
**Definition:** The container that holds all Spring-managed objects (beans)  
**Key Point:** Central registry where Spring stores and retrieves all beans  
**Analogy:** Bookshelf where you ask for a book by title

### 3. DEPENDENCY INJECTION (DI)
**Definition:** Spring provides (injects) required dependencies to your classes  
**Key Point:** Classes don't create their dependencies, Spring provides them  
**Example:** UserController needs UserService → Spring injects it automatically

### 4. SPRING BEANS
**Definition:** Objects managed by Spring IoC container  
**Key Point:** Any class annotated with @Component, @Service, @Repository, @Controller  
**How:** Spring creates one instance and reuses it (singleton by default)

### 5. SPRING BOOT STARTERS
**Definition:** Pre-packaged dependency bundles for common use cases  
**Key Point:** One dependency brings multiple related dependencies  
**Example:** spring-boot-starter-web brings Tomcat, Jackson, Spring MVC, etc.

### 6. AUTO-CONFIGURATION
**Definition:** Spring Boot automatically configures beans based on classpath  
**Key Point:** Sensible defaults - you can override if needed  
**Example:** Add database driver → DataSource auto-configured

### 7. REST API WITH SPRING MVC
**Definition:** Building HTTP APIs that return JSON/XML data  
**Key Annotations:**
- `@RestController` → Marks class as API controller
- `@GetMapping` → Handle GET requests (read data)
- `@PostMapping` → Handle POST requests (create data)
- `@PutMapping` → Handle PUT requests (update data)
- `@DeleteMapping` → Handle DELETE requests (delete data)
- `@PathVariable` → Extract value from URL path
- `@RequestBody` → Convert JSON to Java object

### 8. CRUD OPERATIONS
**Definition:** Create, Read, Update, Delete - basic database operations  
**Mapping:**
- Create → POST
- Read → GET
- Update → PUT
- Delete → DELETE

---

## 🎯 TIER 2: PRODUCTION ESSENTIAL CONCEPTS

### 9. SPRING DATA JPA
**Definition:** Simplifies database operations - no SQL needed  
**Key Point:** Just create interface, Spring implements all methods  
**Example:** extends JpaRepository<Entity, ID> → get save(), findAll(), etc.

### 10. SPRING BOOT ACTUATOR
**Definition:** Production-ready monitoring and management features  
**Key Endpoints:**
- `/actuator/health` → App health status
- `/actuator/metrics` → Performance metrics
- `/actuator/beans` → All beans in context

### 11. CONFIGURATION PROPERTIES
**Definition:** Externalize configuration in application.properties  
**Example:** server.port=8080, spring.datasource.url=...

### 12. PROFILES
**Definition:** Environment-specific configurations (dev, test, prod)  
**Usage:** application-dev.properties, application-prod.properties

---

## 💡 KEY ANNOTATIONS QUICK LOOKUP

| Annotation | Purpose |
|-----------|---------|
| @SpringBootApplication | Main class annotation (enables auto-config, component scan) |
| @RestController | REST API controller |
| @Service | Business logic layer |
| @Repository | Data access layer |
| @Component | Generic Spring-managed component |
| @Autowired | Inject dependency (constructor injection preferred) |
| @Entity | JPA entity (database table) |
| @Id | Primary key |
| @GeneratedValue | Auto-generate primary key values |
| @GetMapping | Handle HTTP GET |
| @PostMapping | Handle HTTP POST |
| @RequestBody | Parse JSON from request |
| @PathVariable | Get value from URL path |
| @Value | Inject property value |

---

## 📋 PROJECT STRUCTURE

```
src/main/java/com/company/project/
  ├── Application.java           → Main class with @SpringBootApplication
  ├── controller/               → REST controllers
  ├── service/                  → Business logic
  ├── repository/               → Data access (JPA repositories)
  ├── model/                    → Entity classes
  └── config/                   → Configuration classes
```

---

## 🚀 QUICK START COMMANDS

- **Create Project:** → start.spring.io
- **Run Application:** → ./mvnw spring-boot:run
- **Build JAR:** → ./mvnw clean package
- **Default Port:** → localhost:8080
- **H2 Console:** → localhost:8080/h2-console

---

## 📚 COMMON SPRING BOOT STARTERS

| Starter | Purpose |
|---------|---------|
| spring-boot-starter-web | REST APIs, web applications |
| spring-boot-starter-data-jpa | Database with JPA/Hibernate |
| spring-boot-starter-security | Authentication & Authorization |
| spring-boot-starter-test | Testing (JUnit, Mockito, etc.) |
| spring-boot-starter-actuator | Production monitoring |
| spring-boot-starter-validation | Bean validation |

---

**💡 TIP:** Constructor injection is the recommended approach in modern Spring Boot. If your class has only ONE constructor, @Autowired is optional!
