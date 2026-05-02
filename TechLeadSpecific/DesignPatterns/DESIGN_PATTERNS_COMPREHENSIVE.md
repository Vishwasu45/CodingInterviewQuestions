# Design Patterns - Comprehensive Reference

## 1. CREATIONAL PATTERNS (Object Creation)

### 1.1 Singleton Pattern
**Purpose**: Ensure only one instance exists
**When to use**: Database connections, Logger, Configuration

```java
public class Singleton {
    private static Singleton instance;
    
    private Singleton() {}
    
    // Thread-safe
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

**Better: Eager Initialization**
```java
public class Singleton {
    private static final Singleton INSTANCE = new Singleton();
    
    private Singleton() {}
    
    public static Singleton getInstance() {
        return INSTANCE;
    }
}
```

**Best: Bill Pugh Singleton**
```java
public class Singleton {
    private Singleton() {}
    
    private static class SingletonHelper {
        private static final Singleton INSTANCE = new Singleton();
    }
    
    public static Singleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}
```

### 1.2 Factory Pattern
**Purpose**: Create objects without specifying exact classes
**When to use**: Different object types based on input

```java
public class PaymentFactory {
    public static Payment createPayment(String type) {
        switch(type) {
            case "CREDIT_CARD":
                return new CreditCardPayment();
            case "PAYPAL":
                return new PayPalPayment();
            case "CRYPTO":
                return new CryptoPayment();
            default:
                throw new IllegalArgumentException("Unknown type");
        }
    }
}

interface Payment {
    void process();
}
```

### 1.3 Builder Pattern
**Purpose**: Create complex objects step by step
**When to use**: Objects with many optional parameters

```java
public class User {
    private String name;
    private String email;
    private int age;
    private String phone;
    
    private User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.phone = builder.phone;
    }
    
    public static class Builder {
        private String name;
        private String email;
        private int age;
        private String phone;
        
        public Builder name(String name) {
            this.name = name;
            return this;
        }
        
        public Builder email(String email) {
            this.email = email;
            return this;
        }
        
        public User build() {
            return new User(this);
        }
    }
}

// Usage
User user = new User.Builder()
    .name("John")
    .email("john@example.com")
    .age(30)
    .build();
```

### 1.4 Abstract Factory Pattern
**Purpose**: Create families of related objects
**When to use**: Multiple themes, platforms

```java
public interface UIFactory {
    Button createButton();
    TextField createTextField();
}

public class DarkThemeFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new DarkButton();
    }
    
    @Override
    public TextField createTextField() {
        return new DarkTextField();
    }
}
```

### 1.5 Prototype Pattern
**Purpose**: Create objects by copying existing one
**When to use**: Expensive object creation

```java
public class Document implements Cloneable {
    private String content;
    
    @Override
    public Document clone() {
        try {
            return (Document) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
```

---

## 2. STRUCTURAL PATTERNS (Object Composition)

### 2.1 Adapter Pattern
**Purpose**: Make incompatible interfaces work together
**When to use**: Legacy system integration

```java
// Target interface
public interface TargetInterface {
    void newMethod();
}

// Old interface
public class OldClass {
    public void oldMethod() {}
}

// Adapter
public class Adapter implements TargetInterface {
    private OldClass oldClass;
    
    @Override
    public void newMethod() {
        oldClass.oldMethod();
    }
}
```

### 2.2 Decorator Pattern
**Purpose**: Add behavior to objects dynamically
**When to use**: Component enhancement, caching

```java
public interface DataSource {
    void read();
    void write();
}

public class FileDataSource implements DataSource {
    @Override
    public void read() { /* Read from file */ }
    @Override
    public void write() { /* Write to file */ }
}

public class EncryptedDataSource implements DataSource {
    private DataSource wrappee;
    
    public EncryptedDataSource(DataSource wrappee) {
        this.wrappee = wrappee;
    }
    
    @Override
    public void read() {
        wrappee.read();
        // Decrypt
    }
    
    @Override
    public void write() {
        // Encrypt
        wrappee.write();
    }
}
```

### 2.3 Facade Pattern
**Purpose**: Simplify complex subsystem
**When to use**: Simplify library usage

```java
// Complex subsystem
public class DatabaseConnection { }
public class AuthService { }
public class LoggingService { }

// Simplified facade
public class AuthFacade {
    private DatabaseConnection db;
    private AuthService auth;
    private LoggingService logging;
    
    public boolean login(String username, String password) {
        logging.log("Login attempt");
        boolean result = auth.authenticate(username, password);
        if (result) {
            db.storeSession(username);
        }
        return result;
    }
}
```

### 2.4 Proxy Pattern
**Purpose**: Provide substitute/placeholder
**When to use**: Lazy loading, access control

```java
public interface Service {
    void doSomething();
}

public class RealService implements Service {
    @Override
    public void doSomething() {
        System.out.println("Doing work...");
    }
}

public class ProxyService implements Service {
    private RealService realService;
    
    @Override
    public void doSomething() {
        if (realService == null) {
            realService = new RealService();
        }
        realService.doSomething();
    }
}
```

### 2.5 Bridge Pattern
**Purpose**: Decouple abstraction from implementation
**When to use**: Multiple implementations

```java
public interface Color {
    void fill();
}

public abstract class Shape {
    protected Color color;
    
    public Shape(Color color) {
        this.color = color;
    }
    
    abstract void draw();
}

public class Circle extends Shape {
    @Override
    void draw() {
        color.fill(); // Use color
    }
}
```

---

## 3. BEHAVIORAL PATTERNS (Object Collaboration)

### 3.1 Strategy Pattern
**Purpose**: Define algorithm family, make interchangeable
**When to use**: Multiple algorithms, payment methods

```java
public interface PaymentStrategy {
    void pay(double amount);
}

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        // Process credit card
    }
}

public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        // Process PayPal
    }
}

public class PaymentProcessor {
    private PaymentStrategy strategy;
    
    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }
    
    public void processPayment(double amount) {
        strategy.pay(amount);
    }
}
```

### 3.2 Observer Pattern
**Purpose**: Notify multiple objects about state change
**When to use**: Event handling, MVC

```java
public interface Observer {
    void update(String message);
}

public class Subject {
    private List<Observer> observers = new ArrayList<>();
    
    public void attach(Observer observer) {
        observers.add(observer);
    }
    
    public void detach(Observer observer) {
        observers.remove(observer);
    }
    
    public void notifyAll(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
```

### 3.3 Command Pattern
**Purpose**: Encapsulate request as object
**When to use**: Undo/redo, queue operations

```java
public interface Command {
    void execute();
    void undo();
}

public class CopyCommand implements Command {
    private TextEditor editor;
    private String backup;
    
    @Override
    public void execute() {
        backup = editor.getText();
        editor.copy();
    }
    
    @Override
    public void undo() {
        editor.setText(backup);
    }
}
```

### 3.4 State Pattern
**Purpose**: Alter behavior based on state
**When to use**: Order states, traffic lights

```java
public interface State {
    void handle(Context context);
}

public class ProcessingState implements State {
    @Override
    public void handle(Context context) {
        System.out.println("Processing...");
        context.setState(new CompletedState());
    }
}

public class Context {
    private State state;
    
    public void setState(State state) {
        this.state = state;
    }
    
    public void request() {
        state.handle(this);
    }
}
```

### 3.5 Template Method Pattern
**Purpose**: Define skeleton, let subclasses fill details
**When to use**: Algorithm framework

```java
public abstract class DataProcessor {
    public final void process() {
        readData();
        validateData();
        transformData();
        saveData();
    }
    
    protected abstract void readData();
    protected abstract void validateData();
    protected abstract void transformData();
    protected abstract void saveData();
}

public class CSVProcessor extends DataProcessor {
    @Override
    protected void readData() { /* CSV reading */ }
    @Override
    protected void validateData() { /* CSV validation */ }
    // ... implement others
}
```

---

## 4. ARCHITECTURAL PATTERNS

### 4.1 MVC (Model-View-Controller)
- Model: Data and business logic
- View: User interface
- Controller: Handles input

### 4.2 MVP (Model-View-Presenter)
- Model: Data
- View: Display
- Presenter: Logic (easier to test)

### 4.3 MVVM (Model-View-ViewModel)
- Model: Data
- View: UI
- ViewModel: Bindings

### 4.4 Dependency Injection
**Types**
- Constructor injection
- Setter injection
- Interface injection

**Benefits**
- Loose coupling
- Easy testing
- Configuration flexibility

---

---

## 5. MICROSERVICES ARCHITECTURE PATTERNS

### 5.1 Service-Oriented Architecture (SOA)
**Purpose**: Break monolith into independently deployable services
**Key Characteristics**:
- Each service owns its data
- Services communicate via APIs (REST, gRPC, messaging)
- Independent deployment and scaling
- Technology agnostic

**Benefits**:
- Scalability: Scale individual services
- Flexibility: Use different tech stacks
- Resilience: Failure in one service doesn't crash all
- Development speed: Teams work independently

**Challenges**:
- Distributed system complexity
- Data consistency issues
- Network latency
- Testing complexity

#### 5.1.1 API Gateway Pattern
**Purpose**: Single entry point for all clients
**Responsibility**: Route requests, authentication, rate limiting

```java
// API Gateway Controller
@RestController
@RequestMapping("/api")
public class APIGatewayController {
    
    @Autowired
    private RestTemplate restTemplate;
    
    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable String id) {
        // Route to user-service
        String url = "http://user-service/users/" + id;
        return restTemplate.getForEntity(url, User.class);
    }
    
    @GetMapping("/users/{id}/orders")
    public ResponseEntity<Orders> getUserOrders(@PathVariable String id) {
        // Route to order-service
        String url = "http://order-service/orders?userId=" + id;
        return restTemplate.getForEntity(url, Orders.class);
    }
}

// Gateway Configuration for Load Balancing
@Configuration
public class GatewayConfig {
    
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    
    @Bean
    public LoadBalancerClient loadBalancerClient() {
        return new RibbonLoadBalancerClient();
    }
}
```

#### 5.1.2 Service Discovery Pattern
**Purpose**: Dynamically discover service locations
**Implementation**: Eureka, Consul, Kubernetes

```java
// Service Registration (Eureka Client)
@SpringBootApplication
@EnableEurekaClient
public class UserServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}

// application.yml
eureka:
  client:
    serviceUrl:
      defaultZone: http://eureka-server:8761/eureka/
  instance:
    preferIpAddress: true
    instance-id: ${spring.application.name}:${server.port}

// Using Service Discovery
@Service
public class OrderService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private DiscoveryClient discoveryClient;
    
    public User getUserInfo(String userId) {
        // Discover user-service dynamically
        List<ServiceInstance> instances = 
            discoveryClient.getInstances("user-service");
        
        if (instances.isEmpty()) {
            throw new ServiceUnavailableException("user-service");
        }
        
        String url = "http://" + instances.get(0).getHost() + 
                     ":" + instances.get(0).getPort() + 
                     "/users/" + userId;
        
        return restTemplate.getForObject(url, User.class);
    }
}
```

#### 5.1.3 Circuit Breaker Pattern
**Purpose**: Prevent cascading failures
**States**: CLOSED (normal), OPEN (failing), HALF_OPEN (testing)
**Implementation**: Hystrix, Resilience4j

```java
// Using Resilience4j
@Service
public class PaymentService {
    
    private final CircuitBreaker circuitBreaker;
    
    public PaymentService() {
        CircuitBreakerConfig config = CircuitBreakerConfig.custom()
            .failureRateThreshold(50.0f)
            .slowCallRateThreshold(50.0f)
            .slowCallDurationThreshold(Duration.ofSeconds(2))
            .waitDurationInOpenState(Duration.ofSeconds(30))
            .permittedNumberOfCallsInHalfOpenState(3)
            .build();
        
        this.circuitBreaker = CircuitBreaker.of("payment-service", config);
    }
    
    public Payment processPayment(PaymentRequest request) {
        try {
            return circuitBreaker.executeSupplier(
                () -> callPaymentGateway(request)
            );
        } catch (CallNotPermittedException e) {
            // Circuit is open
            return handleCircuitOpen(request);
        }
    }
    
    private Payment callPaymentGateway(PaymentRequest request) {
        // Call external payment gateway
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.postForObject(
            "https://payment-gateway/process",
            request,
            Payment.class
        );
    }
    
    private Payment handleCircuitOpen(PaymentRequest request) {
        // Fallback logic
        System.out.println("Payment gateway unavailable, queuing request");
        // Queue for retry later
        return new Payment();
    }
}
```

#### 5.1.4 Retry Pattern with Exponential Backoff
```java
@Service
public class ResilientServiceCaller {
    
    private static final int MAX_RETRIES = 3;
    private static final long INITIAL_WAIT = 1000; // 1 second
    
    public <T> T callWithRetry(Callable<T> operation, Class<T> responseType) 
            throws Exception {
        int retryCount = 0;
        long waitTime = INITIAL_WAIT;
        
        while (retryCount < MAX_RETRIES) {
            try {
                return operation.call();
            } catch (Exception e) {
                retryCount++;
                
                if (retryCount >= MAX_RETRIES) {
                    throw e;
                }
                
                System.out.println("Retry " + retryCount + 
                                 " after " + waitTime + "ms");
                Thread.sleep(waitTime);
                
                // Exponential backoff with jitter
                waitTime = (long) (waitTime * 1.5 + Math.random() * 100);
            }
        }
        throw new RuntimeException("Failed after retries");
    }
}

// Usage
@Service
public class UserService {
    
    @Autowired
    private ResilientServiceCaller caller;
    
    public User getUser(String userId) throws Exception {
        return caller.callWithRetry(
            () -> fetchUserFromDatabase(userId),
            User.class
        );
    }
}
```

### 5.2 Data Management Patterns

#### 5.2.1 Database per Service Pattern
**Principle**: Each microservice has its own database
**Benefits**:
- Data isolation
- Technology freedom
- Independent scaling

**Challenge**: Distributed transactions

```java
// User Service with own database
@SpringBootApplication
public class UserServiceApplication {
    // application.yml points to user_db
}

@Entity
@Table(name = "users")
public class User {
    @Id
    private String userId;
    private String name;
    private String email;
    // ...
}

// Order Service with own database
@SpringBootApplication
public class OrderServiceApplication {
    // application.yml points to order_db
}

@Entity
@Table(name = "orders")
public class Order {
    @Id
    private String orderId;
    private String userId; // Reference, not FK
    private List<OrderItem> items;
    // ...
}
```

#### 5.2.2 Saga Pattern for Distributed Transactions
**Purpose**: Manage transactions across services
**Types**: Orchestration (centralized) vs Choreography (event-driven)

```java
// ORCHESTRATION APPROACH
@Service
public class OrderSagaOrchestrator {
    
    @Autowired
    private OrderService orderService;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private InventoryService inventoryService;
    
    public Order createOrder(OrderRequest request) {
        try {
            // Step 1: Create order
            Order order = orderService.createOrder(request);
            
            // Step 2: Process payment
            Payment payment = paymentService.processPayment(
                order.getId(), 
                request.getAmount()
            );
            
            if (!payment.isSuccessful()) {
                orderService.cancelOrder(order.getId());
                throw new PaymentException("Payment failed");
            }
            
            // Step 3: Reserve inventory
            boolean reserved = inventoryService.reserveItems(
                order.getItems()
            );
            
            if (!reserved) {
                paymentService.refund(payment.getId());
                orderService.cancelOrder(order.getId());
                throw new InventoryException("Items not available");
            }
            
            return order;
            
        } catch (Exception e) {
            // Compensating transactions already handled above
            throw new OrderProcessingException(e);
        }
    }
}

// CHOREOGRAPHY APPROACH (Event-Driven)
@Service
public class OrderService {
    
    @Autowired
    private ApplicationEventPublisher eventPublisher;
    
    public Order createOrder(OrderRequest request) {
        Order order = new Order(request);
        repository.save(order);
        
        // Publish event - other services listen
        eventPublisher.publishEvent(
            new OrderCreatedEvent(this, order.getId())
        );
        
        return order;
    }
}

@Component
public class PaymentEventListener {
    
    @Autowired
    private PaymentService paymentService;
    
    @EventListener
    public void handleOrderCreated(OrderCreatedEvent event) {
        paymentService.processPayment(event.getOrderId());
    }
}

@Component
public class InventoryEventListener {
    
    @Autowired
    private InventoryService inventoryService;
    
    @EventListener
    public void handlePaymentProcessed(PaymentProcessedEvent event) {
        inventoryService.reserveItems(event.getOrderId());
    }
}
```

### 5.3 Communication Patterns

#### 5.3.1 Synchronous Communication (REST/gRPC)
```java
// REST-based communication
@Service
public class OrderService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    public void processOrder(Order order) {
        // Synchronous call to payment service
        PaymentResponse response = restTemplate.postForObject(
            "http://payment-service/process",
            new PaymentRequest(order.getId(), order.getTotal()),
            PaymentResponse.class
        );
        
        if (response.isSuccessful()) {
            order.setStatus("PAID");
        }
    }
}

// gRPC-based communication
@Service
public class GrpcPaymentClient {
    
    private final PaymentServiceGrpc.PaymentServiceBlockingStub stub;
    
    public GrpcPaymentClient(Channel channel) {
        this.stub = PaymentServiceGrpc.newBlockingStub(channel);
    }
    
    public ProcessPaymentResponse processPayment(String orderId, double amount) {
        ProcessPaymentRequest request = ProcessPaymentRequest.newBuilder()
            .setOrderId(orderId)
            .setAmount(amount)
            .build();
        
        return stub.processPayment(request);
    }
}
```

#### 5.3.2 Asynchronous Communication (Message Queue)
```java
// Using RabbitMQ/Kafka
@Service
public class OrderEventPublisher {
    
    @Autowired
    private RabbitTemplate rabbitTemplate;
    
    public void publishOrderCreated(Order order) {
        OrderEvent event = new OrderEvent(
            order.getId(), 
            order.getTotal(), 
            LocalDateTime.now()
        );
        
        rabbitTemplate.convertAndSend(
            "order-exchange",
            "order.created",
            event
        );
    }
}

@Service
public class PaymentEventSubscriber {
    
    @Autowired
    private PaymentService paymentService;
    
    @RabbitListener(queues = "payment-queue")
    public void handleOrderCreated(OrderEvent event) {
        System.out.println("Processing payment for order: " + event.getOrderId());
        paymentService.processPayment(event.getOrderId(), event.getTotal());
    }
}

// Configuration
@Configuration
public class RabbitConfig {
    
    @Bean
    public Exchange orderExchange() {
        return new TopicExchange("order-exchange", true, false);
    }
    
    @Bean
    public Queue paymentQueue() {
        return new Queue("payment-queue", true);
    }
    
    @Bean
    public Binding binding(Queue paymentQueue, Exchange orderExchange) {
        return BindingBuilder.bind(paymentQueue)
            .to(orderExchange)
            .with("order.*");
    }
}
```

### 5.4 Logging & Monitoring Patterns

#### 5.4.1 Distributed Tracing
```java
// Using Spring Cloud Sleuth + Zipkin
// application.yml
spring:
  sleuth:
    sampler:
      probability: 1.0
  zipkin:
    base-url: http://zipkin-server:9411

@Service
public class OrderService {
    
    @Autowired
    private Tracer tracer;
    
    public Order createOrder(OrderRequest request) {
        // Sleuth automatically creates trace ID and span ID
        Span span = tracer.currentSpan();
        span.tag("service", "order-service");
        span.tag("operation", "createOrder");
        
        // Logs will include trace ID
        logger.info("Creating order for user: " + request.getUserId());
        
        return new Order();
    }
}
```

#### 5.4.2 Centralized Logging
```java
// ELK Stack (Elasticsearch, Logstash, Kibana)
// logback-spring.xml
<appender name="STASH" class="net.logstash.logback.appender.LogstashTcpSocketAppender">
    <destination>logstash-server:5000</destination>
    <encoder class="net.logstash.logback.encoder.LogstashEncoder">
        <customFields>{"service":"order-service"}</customFields>
    </encoder>
</appender>

// Or use Splunk, DataDog, etc.
@Service
public class LoggingService {
    
    private static final Logger logger = 
        LoggerFactory.getLogger(LoggingService.class);
    
    public void logOrderEvent(OrderEvent event) {
        MDC.put("orderId", event.getOrderId());
        MDC.put("service", "order-service");
        
        logger.info("Order processed: {}", event);
        
        MDC.remove("orderId");
    }
}
```

### 5.5 Deployment Patterns

#### 5.5.1 Container-based Deployment (Docker)
```dockerfile
# Dockerfile for microservice
FROM openjdk:11-jre-slim
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
EXPOSE 8080
```

#### 5.5.2 Kubernetes Orchestration
```yaml
# Kubernetes Deployment
apiVersion: apps/v1
kind: Deployment
metadata:
  name: order-service
spec:
  replicas: 3
  selector:
    matchLabels:
      app: order-service
  template:
    metadata:
      labels:
        app: order-service
    spec:
      containers:
      - name: order-service
        image: myregistry/order-service:1.0
        ports:
        - containerPort: 8080
        env:
        - name: DATABASE_URL
          valueFrom:
            configMapKeyRef:
              name: app-config
              key: db-url
        resources:
          requests:
            memory: "256Mi"
            cpu: "250m"
          limits:
            memory: "512Mi"
            cpu: "500m"
        livenessProbe:
          httpGet:
            path: /actuator/health
            port: 8080
          initialDelaySeconds: 30
          periodSeconds: 10

---
apiVersion: v1
kind: Service
metadata:
  name: order-service
spec:
  selector:
    app: order-service
  ports:
  - protocol: TCP
    port: 80
    targetPort: 8080
  type: LoadBalancer
```

### 5.6 Microservices Best Practices

**Design Principles**:
- [ ] Single Responsibility: Each service does one thing
- [ ] Autonomy: Services are independently deployable
- [ ] Clear Contracts: Well-defined APIs
- [ ] Observable: Proper logging and monitoring
- [ ] Resilient: Handle failures gracefully

**Common Mistakes to Avoid**:
- ❌ Distributed monolith (too fine-grained services)
- ❌ Chatty interfaces (too many service calls)
- ❌ Shared databases
- ❌ Synchronous everywhere
- ❌ No monitoring or logging

**Key Metrics to Monitor**:
- Response time
- Error rate
- Request throughput
- Service availability
- Database performance

**Tools & Frameworks**:
- Service Discovery: Eureka, Consul, Kubernetes DNS
- API Gateway: Spring Cloud Gateway, Kong, AWS API Gateway
- Circuit Breaker: Hystrix, Resilience4j
- Messaging: RabbitMQ, Kafka, AWS SQS
- Monitoring: Prometheus, Grafana, Datadog
- Tracing: Zipkin, Jaeger
- Logging: ELK Stack, Splunk

---

## Interview Tips
- [ ] Know 5-7 patterns well
- [ ] Understand when to use each
- [ ] Can implement from scratch
- [ ] Know trade-offs
- [ ] Can recognize patterns in code
- [ ] Discuss Spring integration
- [ ] Mention real-world usage
- [ ] Explain microservices benefits and challenges
- [ ] Can discuss Saga pattern implementation
- [ ] Know service discovery and circuit breaker patterns
- [ ] Can explain distributed transaction handling
- [ ] Familiar with container orchestration (Kubernetes)

