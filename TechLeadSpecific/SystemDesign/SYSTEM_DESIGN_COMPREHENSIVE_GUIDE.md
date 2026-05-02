# Tech Lead System Design - Comprehensive Guide

## 1. SYSTEM DESIGN FUNDAMENTALS

### 1.1 Key Design Principles
- **Scalability**: Handle growing users/data
- **Reliability**: System works under failures
- **Availability**: System is operational 24/7
- **Maintainability**: Easy to understand and modify
- **Performance**: Fast response times
- **Security**: Protect user data

### 1.2 Design Interview Patterns

#### CAP Theorem
- **Consistency**: All nodes see same data
- **Availability**: All nodes respond
- **Partition Tolerance**: System works despite network partitions
- Trade-off: Choose 2 of 3

#### ACID vs BASE
**ACID (Databases)**
- Atomicity: All or nothing
- Consistency: Valid state transitions
- Isolation: Concurrent independence
- Durability: Persisted after commit

**BASE (NoSQL)**
- Basically Available: Always available
- Soft state: May change without input
- Eventually Consistent: Consistency over time

---

## 2. COMMUNICATION PATTERNS

### 2.1 Synchronous Communication
```
Client → Server → Response (Blocking)
```
- REST APIs
- gRPC
- Pros: Immediate feedback
- Cons: Blocking, slower, coupling

### 2.2 Asynchronous Communication
```
Producer → Message Queue → Consumer
```
- Message queues (RabbitMQ, Kafka)
- Event streaming
- Pros: Decoupled, scalable
- Cons: Eventual consistency, complexity

### 2.3 Pub-Sub Pattern
```
Publisher → Event Bus → Multiple Subscribers
```
- Event-driven architecture
- Kafka topics
- Redis pub-sub

---

## 3. SYSTEM COMPONENTS

### 3.1 Database Selection
**Relational (SQL)**
- MySQL, PostgreSQL
- Structured data
- ACID guarantees
- Good for: Financial, transactional data

**NoSQL (Document)**
- MongoDB, CouchDB
- Unstructured data
- Horizontal scaling
- Good for: User profiles, logs

**Key-Value Store**
- Redis, Memcached
- Fast access
- In-memory
- Good for: Caching, sessions

**Graph Database**
- Neo4j
- Relationship-heavy
- Good for: Social networks, recommendations

**Time-Series**
- InfluxDB, Prometheus
- Time-ordered data
- Good for: Metrics, monitoring

### 3.2 Caching Strategy
**Cache Invalidation**
- TTL (Time To Live)
- LRU (Least Recently Used)
- Write-through
- Write-back

**Cache Placement**
- Client-side
- Server-side
- CDN

---

## 4. SCALABILITY PATTERNS

### 4.1 Vertical Scaling
```
Single Server → Bigger Server
```
- Increase CPU, RAM, Storage
- Simpler but limited
- Single point of failure

### 4.2 Horizontal Scaling
```
Single Server → Multiple Servers
```
- Add more machines
- Load balancing
- Better reliability

### 4.3 Load Balancing
**Algorithms**
- Round Robin: Cycle through servers
- Least Connections: Send to least busy
- IP Hash: Same user always same server
- Weighted: Distribute by capacity

**Implementations**
- Nginx
- HAProxy
- AWS ELB, ALB

### 4.4 Database Scaling
**Replication**
- Master-Slave
- Multi-Master
- Read replicas

**Sharding**
- Hash-based
- Range-based
- Directory-based

---

## 5. COMMON DESIGN PATTERNS

### 5.1 Microservices Architecture
```
Monolith → API Gateway → Multiple Services
```
- Independent services
- Own databases
- Deployed separately
- Challenges: Distributed tracing, network latency

### 5.2 Circuit Breaker Pattern
```
Open → Half-Open → Closed
```
- Prevents cascading failures
- Fallback mechanisms
- Gradual recovery

### 5.3 Bulkhead Pattern
```
Isolate resources for different requests
```
- Thread pool per service
- Prevents resource exhaustion
- Fault isolation

### 5.4 API Gateway Pattern
```
Clients → API Gateway → Services
```
- Single entry point
- Rate limiting
- Authentication
- Request routing

---

## 6. DATA CONSISTENCY PATTERNS

### 6.1 Eventual Consistency
```
Write → Replicate → Eventually consistent across nodes
```
- Accept temporary inconsistency
- Better availability
- Used in distributed systems

### 6.2 Strong Consistency
```
Write → Immediate visibility across all
```
- Always correct data
- Slower
- Harder to scale

### 6.3 Distributed Transactions
**Two-Phase Commit**
- Prepare phase
- Commit phase
- Blocking, slow

**Saga Pattern**
- Local transactions
- Compensating transactions
- Non-blocking

---

## 7. MONITORING & OBSERVABILITY

### 7.1 Metrics
- Throughput: Requests/sec
- Latency: Response time
- Error rate: % failed requests
- Saturation: Resource utilization

### 7.2 Logging
- Structured logging (JSON)
- Centralized (ELK, Splunk)
- Log levels (DEBUG, INFO, WARN, ERROR)

### 7.3 Tracing
- Distributed tracing (Jaeger, Zipkin)
- Track request flow
- Identify bottlenecks

### 7.4 Alerting
- Alert thresholds
- On-call rotation
- Incident response

---

## 8. SECURITY CONSIDERATIONS

### 8.1 Authentication
- OAuth 2.0
- JWT (JSON Web Tokens)
- Session-based

### 8.2 Authorization
- Role-based (RBAC)
- Attribute-based (ABAC)
- Permission-based

### 8.3 Data Protection
- Encryption at rest
- Encryption in transit (TLS/SSL)
- Key management (KMS)

### 8.4 Network Security
- Firewall rules
- VPC isolation
- DDoS protection

---

## 9. CASE STUDY EXAMPLES

### 9.1 URL Shortener (bit.ly)
**Requirements**
- Short unique IDs
- Redirect with minimal latency
- Track analytics

**Architecture**
```
Write: Request → Service → Database → Cache
Read: Request → Cache/LB → Service → Database
```

**Key Decisions**
- Base62 encoding for IDs
- Redis for caching
- Master-slave replication

### 9.2 Social Media Feed (Instagram)
**Requirements**
- Billions of posts
- Real-time feed
- Follow relationships

**Architecture**
```
Post Service → Message Queue → Feed Service → Cache → User
```

**Key Decisions**
- Event sourcing for posts
- Kafka for fan-out
- Graph DB for social graph
- Redis for feed cache

### 9.3 Payment System (Stripe)
**Requirements**
- Transactional consistency
- PCI compliance
- High availability

**Architecture**
```
Client → API Gateway → Payment Service → Database (Strong Consistency)
```

**Key Decisions**
- PostgreSQL for ACID
- Synchronous processing
- Idempotency keys
- Audit logging

---

## 10. ESTIMATION TECHNIQUES

### 10.1 Server Estimation
```
QPS = Requests/second
Response time (ms) → needed to reserve
Server throughput = 1000 / response_time

Servers needed = QPS / throughput
```

### 10.2 Storage Estimation
```
Data per request × Daily requests × Retention days
```

### 10.3 Bandwidth Estimation
```
Storage per request × QPS × 8 bits per byte
```

---

## Interview Checklist
- [ ] Clarify requirements (functional & non-functional)
- [ ] Define core entities & relationships
- [ ] Design APIs
- [ ] Choose technologies
- [ ] Design database schema
- [ ] Handle scalability
- [ ] Plan caching strategy
- [ ] Discuss failure scenarios
- [ ] Plan monitoring & logging
- [ ] Discuss security
- [ ] Calculate capacity

