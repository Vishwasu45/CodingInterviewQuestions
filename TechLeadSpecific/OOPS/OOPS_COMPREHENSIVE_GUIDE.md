# Object-Oriented Programming (OOPS) Principles

## 1. FOUR PILLARS OF OOPS

### 1.1 Encapsulation
**Definition**: Bundle data (attributes) and methods together, hide internal details
**Purpose**: Data protection, controlled access

```java
public class BankAccount {
    // Private data - hidden from outside
    private double balance;
    private String accountNumber;
    
    // Public methods - controlled access
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
    
    // Getter - read-only access
    public double getBalance() {
        return balance;
    }
}
```

**Benefits**
- Data integrity (validation before modification)
- Change internal implementation without affecting external code
- Single source of truth

### 1.2 Inheritance
**Definition**: Child class inherits properties and methods from parent class
**Purpose**: Code reuse, establish hierarchy

```java
// Parent class
public class Animal {
    protected String name;
    
    public void eat() {
        System.out.println(name + " is eating");
    }
}

// Child class
public class Dog extends Animal {
    @Override
    public void eat() {
        System.out.println(name + " is eating dog food");
    }
    
    public void bark() {
        System.out.println(name + " is barking");
    }
}
```

**Types of Inheritance**
- Single: One parent, one child
- Multi-level: Grandparent → Parent → Child
- Hierarchical: One parent, multiple children
- Multiple: Multiple parents (via interfaces in Java)

**IS-A Relationship**
- Dog IS-A Animal
- Car IS-A Vehicle

### 1.3 Polymorphism
**Definition**: Objects can take multiple forms, methods behave differently
**Purpose**: Flexibility, extensibility

#### Method Overriding (Runtime Polymorphism)
```java
Animal animal = new Dog();
animal.eat(); // Calls Dog's eat method, not Animal's
```

#### Method Overloading (Compile-time Polymorphism)
```java
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public String add(String a, String b) {
        return a + b;
    }
}
```

**Benefits**
- Write flexible code
- Easy to extend without modifying existing code
- Loose coupling

### 1.4 Abstraction
**Definition**: Hide complex implementation, expose only essential features
**Purpose**: Simplify complexity, define contracts

```java
// Abstract class
public abstract class DatabaseConnection {
    // Abstract method - contract
    public abstract void connect();
    
    // Concrete method
    public void executeQuery(String sql) {
        connect();
        // Execute query
    }
}

// Implementation
public class MySQLConnection extends DatabaseConnection {
    @Override
    public void connect() {
        System.out.println("Connecting to MySQL");
    }
}
```

**Abstraction via Interfaces**
```java
public interface PaymentProcessor {
    void processPayment(double amount);
    boolean validatePayment();
}

public class StripeProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        // Stripe-specific implementation
    }
    
    @Override
    public boolean validatePayment() {
        return true;
    }
}
```

---

## 2. SOLID PRINCIPLES

### 2.1 Single Responsibility Principle (SRP)
**Definition**: A class should have only one reason to change
**Meaning**: One class, one responsibility

```java
// ❌ Bad: Multiple responsibilities
public class User {
    public void saveToDatabase() { }
    public void sendEmail() { }
    public void generateReport() { }
}

// ✅ Good: Single responsibility each
public class User {
    private String name;
    private String email;
    
    // User properties only
}

public class UserRepository {
    public void save(User user) { }
}

public class EmailService {
    public void sendEmail(String to) { }
}

public class ReportGenerator {
    public void generate(User user) { }
}
```

**Benefits**
- Easier to test (one responsibility = one test focus)
- Easier to maintain
- Better code organization

### 2.2 Open/Closed Principle (OCP)
**Definition**: Open for extension, closed for modification
**Meaning**: Add new functionality without changing existing code

```java
// ❌ Bad: Must modify existing code
public class PaymentProcessor {
    public void processPayment(String type) {
        if ("CREDIT_CARD".equals(type)) {
            // Process credit card
        } else if ("PAYPAL".equals(type)) {
            // Process PayPal
        }
        // Adding new payment type requires modifying this method
    }
}

// ✅ Good: Extend via inheritance/implementation
public interface PaymentStrategy {
    void process(double amount);
}

public class CreditCardProcessor implements PaymentStrategy {
    @Override
    public void process(double amount) {
        // Process credit card
    }
}

public class PayPalProcessor implements PaymentStrategy {
    @Override
    public void process(double amount) {
        // Process PayPal
    }

// New processor - no modification needed
public class CryptoProcessor implements PaymentStrategy {
    @Override
    public void process(double amount) {
        // Process crypto
    }
}
```

**Benefits**
- Easier to extend
- Reduces bugs
- Improves maintainability

### 2.3 Liskov Substitution Principle (LSP)
**Definition**: Objects of a superclass should be replaceable with objects of its subclasses
**Meaning**: Derived class can substitute base class

```java
// ❌ Bad: Violates LSP
public class Bird {
    public void fly() { }
}

public class Penguin extends Bird {
    @Override
    public void fly() {
        throw new UnsupportedOperationException("Penguins can't fly");
    }
}

// ✅ Good: Proper abstraction
public abstract class Bird { }

public interface Flyable {
    void fly();
}

public class Sparrow extends Bird implements Flyable {
    @Override
    public void fly() {
        // Sparrow flies
    }
}

public class Penguin extends Bird {
    // No fly method - penguin doesn't fly
}
```

### 2.4 Interface Segregation Principle (ISP)
**Definition**: Clients shouldn't depend on interfaces they don't use
**Meaning**: Create specific interfaces, not fat interfaces

```java
// ❌ Bad: One fat interface
public interface Worker {
    void work();
    void eat();
    void sleep();
}

public class Robot implements Worker {
    @Override
    public void work() { }
    
    @Override
    public void eat() {
        // Robot doesn't need this
        throw new UnsupportedOperationException();
    }
}

// ✅ Good: Specific interfaces
public interface Workable {
    void work();
}

public interface Eatable {
    void eat();
}

public class Robot implements Workable {
    @Override
    public void work() { }
}

public class Human implements Workable, Eatable {
    @Override
    public void work() { }
    
    @Override
    public void eat() { }
}
```

### 2.5 Dependency Inversion Principle (DIP)
**Definition**: Depend on abstractions, not concrete implementations
**Meaning**: Use interfaces/abstract classes

```java
// ❌ Bad: Depends on concrete class
public class PaymentService {
    private StripeProcessor processor = new StripeProcessor();
    
    public void pay(double amount) {
        processor.process(amount);
    }
}

// ✅ Good: Depends on abstraction
public class PaymentService {
    private PaymentProcessor processor;
    
    // Injection via constructor
    public PaymentService(PaymentProcessor processor) {
        this.processor = processor;
    }
    
    public void pay(double amount) {
        processor.process(amount);
    }
}

interface PaymentProcessor {
    void process(double amount);
}
```

---

## 3. ACCESS MODIFIERS

| Modifier | Class | Package | Subclass | Global |
|----------|-------|---------|----------|--------|
| public | ✓ | ✓ | ✓ | ✓ |
| protected | ✓ | ✓ | ✓ | ✗ |
| default | ✓ | ✓ | ✗ | ✗ |
| private | ✓ | ✗ | ✗ | ✗ |

---

## 4. CLASS vs INTERFACE vs ABSTRACT CLASS

| Feature | Class | Interface | Abstract Class |
|---------|-------|-----------|-----------------|
| Instantiation | Yes | No | No |
| Methods | Concrete + Abstract | Abstract only | Both |
| Variables | Any access | public static final | Any access |
| Constructor | Yes | No | Yes |
| Multiple Inheritance | No | Yes | No (Java) |
| Use Case | General | Contract | Partial implementation |

---

## 5. COMPOSITION vs INHERITANCE

**Inheritance (IS-A)**
```java
class Dog extends Animal { }
// Dog IS-A Animal
```

**Composition (HAS-A)**
```java
class Car {
    private Engine engine;  // Car HAS-A Engine
}
```

**When to use each**
- Inheritance: True is-a relationship
- Composition: More flexible, prefer when possible

**Favor composition over inheritance**
```java
// ❌ Bad: Tight coupling via inheritance
public class MailSender extends EmailService { }

// ✅ Good: Composition provides flexibility
public class NotificationService {
    private EmailService emailService;
    private SMSService smsService;
    
    public void notify(String channel) {
        if ("email".equals(channel)) {
            emailService.send();
        } else if ("sms".equals(channel)) {
            smsService.send();
        }
    }
}
```

---

## 6. IMMUTABILITY

**Benefits**
- Thread-safe
- Easier to reason about
- Can be cached

```java
public final class ImmutableUser {
    private final String name;
    private final String email;
    private final int age;
    
    public ImmutableUser(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
    
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    
    // No setters
}
```

---

## Interview Checklist
- [ ] Understand all 4 pillars deeply
- [ ] Know SOLID principles well
- [ ] Can identify violations in code
- [ ] Can refactor code to follow principles
- [ ] Understand trade-offs
- [ ] Can discuss design decisions
- [ ] Know inheritance vs composition
- [ ] Understand access modifiers usage

