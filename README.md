Content Calendar API: Spring Boot 3 Project Learnings
This project is a "Content Calendar" REST API, based on the "Spring Boot 3 Crash Course" by Dan Vega. This file summarizes the key technical concepts and "production-ready" practices learned by building this application from scratch.   

The application is a simple REST API that allows a user to manage content (blog posts, videos, etc.) in a content calendar. It supports full CRUD (Create, Read, Update, Delete) operations.

Key Concepts & Project Learnings
1. Core Spring Framework Concepts
Inversion of Control (IoC): This is the fundamental principle of Spring. Instead of our classes creating their own dependencies (e.g., new ContentRepository()), we "invert" that control and let the Spring ApplicationContext (the "container") create and manage these objects for us.   

Dependency Injection (DI): This is the pattern Spring uses to achieve IoC. We "declare" our dependencies, and Spring "injects" them.

Constructor Injection: This is the recommended form of DI. The ContentController requests a ContentRepository in its constructor, and Spring provides the correct implementation. This makes our code loosely coupled and far easier to unit test.   

Spring Beans & Component Scanning: We learned how Spring finds our code. By annotating classes with @Component (or specializations like @RestController, @Service, and @Repository), we mark them as "Beans" that Spring should create and manage.   

2. Building a REST API (Web Layer)
Spring MVC: We used the Spring MVC framework to handle all web requests. We learned about the "Front Controller" pattern, where a central DispatcherServlet routes all incoming HTTP requests to the correct controller method.   

@RestController: This annotation is a shortcut that combines @Controller and @ResponseBody. It tells Spring that this class will handle HTTP requests and that the return values (like a List<Content>) should be converted directly into JSON, not used to find an HTML template.   

Full CRUD Endpoints: We implemented all standard CRUD operations, mapping them to the correct HTTP methods :   

Create: POST with @PostMapping

Read (All): GET with @GetMapping

Read (One): GET with @GetMapping("/{id}")

Update: PUT with @PutMapping("/{id}")

Delete: DELETE with @DeleteMapping("/{id}")

Key Web Annotations:

@RequestBody: Automatically converts an incoming JSON payload from the request body into our Content Java object.   

@PathVariable: Binds a value from the URL (like the id) to a method parameter.   

@Valid & @ResponseStatus: Used to trigger data validation and return correct HTTP status codes (like 201 Created or 204 No Content).   

Java Records: We used a modern Java Record for our Content model, which is a perfect, simple way to create an immutable data-carrier class.   

3. Data Access & Persistence (Data Layer)
Spring Data JDBC: We used Spring Data JDBC, which is a simpler abstraction than Spring Data JPA. It gives us the power of repositories without the complexity of a full ORM (Object-Relational Mapper) like Hibernate.   

Repository Interface: This is the magic of Spring Data. We simply created a ContentRepository interface that extends ListCrudRepository. Spring automatically writes the implementation class for us at runtime, giving us save(), findById(), findAll(), delete(), and more, for free.   

Query Derivation: A powerful feature where Spring automatically creates a SQL query from the method name. We created List<Content> findAllByTitleContains(String keyword); and Spring knew to generate a SELECT... WHERE title LIKE... query.   

@Query Annotation: For any query too complex for a method name, we used the @Query annotation to write our own custom SQL and map the results.   

4. Production-Ready Features
Externalized Configuration: We learned to never hardcode configuration (like database passwords) in our Java code. All configuration was "externalized" into the application.properties file.   

Spring Profiles: This is the "killer feature" for managing environments. We created profile-specific files:

application-dev.properties (to use a simple H2 in-memory database)

application-production.properties (to connect to a real PostgreSQL database) We then activate the "production" profile on the server, and the application loads the correct settings.   

Spring Boot Actuator: We added the actuator starter to get production-grade monitoring endpoints. This instantly gave us URLs like /actuator/health (to see if the app is "UP") and /actuator/mappings (to see all registered URL paths).   

5. Packaging & Deployment
Uber Jar (mvn clean package): We learned to package the entire application, including the embedded Tomcat server, into a single "fat" or "uber" jar. This file is all that's needed to run the app anywhere with Java using java -jar....   

Container Image (mvn spring-boot:build-image): We also used Cloud Native Buildpacks to create a production-optimized Docker container image without writing a Dockerfile.   

Cloud Deployment (PaaS): We deployed the application to Railway by connecting our GitHub repository, provisioning a PostgreSQL database, and setting our production environment variables (like DB_PASSWORD and SPRING_PROFILES_ACTIVE=production).   

Technology Stack
Framework: Spring Boot 3

Language: Java 17+ (using Java Records)

Web: Spring MVC (for REST APIs)

Data: Spring Data JDBC

Database: H2 (for dev), PostgreSQL (for prod)

Monitoring: Spring Boot Actuator

Build: Maven

Deployment: Railway (PaaS)

Key Files to Study
.../model/Content.java: The Java Record that defines our application's data.

.../controller/ContentController.java: The REST API layer (handles all HTTP requests).

.../repository/ContentRepository.java: The Data Access Layer (handles database queries).

pom.xml: The project's "recipe," showing all the spring-boot-starter dependencies.

.../resources/application.properties: The central configuration file.

.../resources/application-production.properties: The production-specific configuration.
