# Spring Boot Backend Developer Guide

## 1. SPRING BOOT FUNDAMENTALS

### 1.1 What is Spring Boot?
- Simplifies Spring application development
- Opinionated defaults
- Embedded servers (Tomcat, Jetty)
- Minimal configuration
- Production-ready

### 1.2 Key Annotations
```java
@SpringBootApplication  // Main entry point
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

@RestController         // REST endpoint
@Service                // Business logic
@Repository             // Data access layer
@Component              // Generic bean
@Configuration          // Configuration class
@Bean                   // Create beans
```

---

## 2. REST API DESIGN

### 2.1 REST Principles
- **Client-Server**: Separation of concerns
- **Stateless**: Each request has all info
- **Cacheable**: Responses should be cacheable
- **Uniform Interface**: Consistent API

### 2.2 HTTP Methods
| Method | Purpose | Body | Safe | Idempotent |
|--------|---------|------|------|------------|
| GET | Retrieve | No | Yes | Yes |
| POST | Create | Yes | No | No |
| PUT | Replace | Yes | No | Yes |
| PATCH | Partial update | Yes | No | No |
| DELETE | Delete | No | No | Yes |

### 2.3 REST Controller Example
```java
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // GET /api/users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAll());
    }
    
    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    // POST /api/users
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User created = userService.save(user);
        return ResponseEntity.status(201).body(created);
    }
    
    // PUT /api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User userDetails) {
        return ResponseEntity.ok(userService.update(id, userDetails));
    }
    
    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
```

### 2.4 HTTP Status Codes
| Code | Meaning | Use Case |
|------|---------|----------|
| 200 | OK | Successful GET, PUT, PATCH |
| 201 | Created | Successful POST |
| 204 | No Content | Successful DELETE |
| 400 | Bad Request | Invalid input |
| 401 | Unauthorized | Authentication failed |
| 403 | Forbidden | Not authorized |
| 404 | Not Found | Resource not found |
| 409 | Conflict | Duplicate entry |
| 500 | Server Error | Internal error |

---

## 3. MICROSERVICES ARCHITECTURE

### 3.1 Service Communication
```
API Gateway → User Service → Database
           → Order Service → Database
           → Product Service → Database
```

### 3.2 Service-to-Service Communication
```java
@Service
public class OrderService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    public Order createOrder(Long userId, Long productId) {
        // Call user service
        User user = restTemplate.getForObject(
            "http://user-service/api/users/" + userId,
            User.class);
        
        // Call product service
        Product product = restTemplate.getForObject(
            "http://product-service/api/products/" + productId,
            Product.class);
        
        return new Order(user, product);
    }
}
```

### 3.3 API Gateway Pattern
```java
@Configuration
@EnableWebFlux
public class GatewayConfig {
    
    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("user-service", r -> r
                .path("/users/**")
                .uri("http://user-service"))
            .route("order-service", r -> r
                .path("/orders/**")
                .uri("http://order-service"))
            .build();
    }
}
```

---

## 4. DATABASE ACCESS WITH JPA/HIBERNATE

### 4.1 Entity Mapping
```java
@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(name = "full_name")
    private String fullName;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
```

### 4.2 Repository
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Custom queries using method names
    Optional<User> findByEmail(String email);
    List<User> findByDepartmentId(Long deptId);
    
    // JPQL queries
    @Query("SELECT u FROM User u WHERE u.email = ?1")
    Optional<User> findUserByEmail(String email);
    
    // Native SQL
    @Query(value = "SELECT * FROM users WHERE id = ?1", 
           nativeQuery = true)
    User findUserById(Long id);
}
```

### 4.3 Service Layer
```java
@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User createUser(User user) {
        // Business logic validation
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new DuplicateEmailException();
        }
        return userRepository.save(user);
    }
    
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
```

### 4.4 JPA Relationships
```java
// One-to-One
@OneToOne
@JoinColumn(name = "profile_id")
private Profile profile;

// One-to-Many
@OneToMany(mappedBy = "user")
private List<Order> orders;

// Many-to-One
@ManyToOne
@JoinColumn(name = "user_id")
private User user;

// Many-to-Many
@ManyToMany
@JoinTable(name = "user_roles",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "role_id"))
private List<Role> roles;
```

---

## 5. SPRING SECURITY

### 5.1 Basic Security Configuration
```java
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                .antMatchers("/public/**").permitAll()
                .antMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            .and()
                .httpBasic();
    }
}
```

### 5.2 JWT Authentication
```java
@Component
public class JwtProvider {
    
    @Value("${jwt.secret}")
    private String secretKey;
    
    public String generateToken(String username) {
        return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 86400000))
            .signWith(SignatureAlgorithm.HS512, secretKey)
            .compact();
    }
    
    public String getUsernameFromToken(String token) {
        return Jwts.parser()
            .setSigningKey(secretKey)
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    }
}
```

### 5.3 OAuth2 with Spring Security
```java
@Configuration
@EnableOAuth2Sso
public class OAuth2Config extends WebSecurityConfigurerAdapter {
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                .antMatchers("/", "/login**").permitAll()
                .anyRequest().authenticated();
    }
}
```

---

## 6. TESTING

### 6.1 Unit Testing
```java
@RunWith(MockitoRunner.class)
public class UserServiceTest {
    
    @InjectMocks
    private UserService userService;
    
    @Mock
    private UserRepository userRepository;
    
    @Test
    public void testCreateUser() {
        User user = new User("test@example.com");
        when(userRepository.save(user)).thenReturn(user);
        
        User result = userService.createUser(user);
        
        assertEquals("test@example.com", result.getEmail());
        verify(userRepository, times(1)).save(user);
    }
}
```

### 6.2 Integration Testing
```java
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControllerIntegrationTest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Test
    public void testCreateUser() {
        User user = new User("test@example.com");
        ResponseEntity<User> response = restTemplate.postForEntity(
            "/api/users", user, User.class);
        
        assertEquals(201, response.getStatusCodeValue());
        assertEquals("test@example.com", response.getBody().getEmail());
    }
}
```

---

## 7. EXCEPTION HANDLING

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            EntityNotFoundException ex) {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponse("NOT_FOUND", ex.getMessage()));
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationError(
            MethodArgumentNotValidException ex) {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(new ErrorResponse("VALIDATION_ERROR", 
                ex.getBindingResult().getFieldError().getDefaultMessage()));
    }
}
```

---

## 8. CONFIGURATION

### 8.1 Application Properties
```properties
# Server
server.port=8080
server.servlet.context-path=/api

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update

# Logging
logging.level.root=INFO
logging.level.com.myapp=DEBUG

# JWT
jwt.secret=my-secret-key
jwt.expiration=86400000
```

### 8.2 Environment-specific Properties
```
application.properties          # Default
application-dev.properties      # Development
application-prod.properties     # Production
```

---

## Interview Checklist
- [ ] Know Spring lifecycle
- [ ] Understand dependency injection
- [ ] Can design REST APIs
- [ ] Know JPA/Hibernate
- [ ] Understand transactions
- [ ] Can implement security
- [ ] Know testing frameworks
- [ ] Can handle exceptions properly
- [ ] Understand microservices
- [ ] Know Spring Boot best practices

