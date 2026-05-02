# SQL and Database Optimization Guide

## 1. SQL BASICS

### 1.1 CRUD Operations
```sql
-- CREATE (INSERT)
INSERT INTO users (email, name, age) 
VALUES ('john@example.com', 'John', 30);

-- READ (SELECT)
SELECT * FROM users WHERE id = 1;
SELECT email, name FROM users WHERE age > 25;

-- UPDATE
UPDATE users SET name = 'Jane' WHERE id = 1;

-- DELETE
DELETE FROM users WHERE id = 1;
```

### 1.2 Data Types
- INT, BIGINT - Integer numbers
- DECIMAL(10,2) - Precise decimal
- VARCHAR(255) - String up to 255 chars
- TEXT - Large text
- DATE, DATETIME - Date and time
- BOOLEAN - True/False
- JSON - JSON data

---

## 2. JOINS

### 2.1 Inner Join
```sql
SELECT users.name, orders.order_date
FROM users
INNER JOIN orders ON users.id = orders.user_id;
-- Only matching records from both tables
```

### 2.2 Left Join
```sql
SELECT users.name, COUNT(orders.id) as order_count
FROM users
LEFT JOIN orders ON users.id = orders.user_id
GROUP BY users.id;
-- All users, even if no orders
```

### 2.3 Right Join
```sql
SELECT users.name, orders.order_date
FROM users
RIGHT JOIN orders ON users.id = orders.user_id;
-- All orders, even if user deleted
```

### 2.4 Full Outer Join
```sql
SELECT users.name, orders.order_date
FROM users
FULL OUTER JOIN orders ON users.id = orders.user_id;
-- All records from both tables
```

### 2.5 Self Join
```sql
SELECT e1.name as employee, e2.name as manager
FROM employees e1
JOIN employees e2 ON e1.manager_id = e2.id;
```

---

## 3. AGGREGATION

```sql
-- COUNT
SELECT COUNT(*) FROM users;  -- Total records
SELECT COUNT(email) FROM users;  -- Non-null emails

-- SUM
SELECT SUM(order_total) FROM orders;  -- Total revenue

-- AVG
SELECT AVG(age) FROM users;  -- Average age

-- MIN/MAX
SELECT MIN(price), MAX(price) FROM products;

-- GROUP BY
SELECT department, COUNT(*) as emp_count
FROM employees
GROUP BY department;

-- HAVING
SELECT department, AVG(salary) as avg_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 50000;
```

---

## 4. SUBQUERIES

```sql
-- Scalar subquery (returns one value)
SELECT * FROM users 
WHERE salary > (SELECT AVG(salary) FROM users);

-- IN subquery
SELECT * FROM users 
WHERE department_id IN (SELECT id FROM departments WHERE budget > 100000);

-- EXISTS subquery
SELECT * FROM users u
WHERE EXISTS (SELECT 1 FROM orders o WHERE o.user_id = u.id);

-- Correlated subquery
SELECT u.name, (SELECT COUNT(*) FROM orders WHERE user_id = u.id) as order_count
FROM users u;
```

---

## 5. WINDOW FUNCTIONS

```sql
-- ROW_NUMBER: Sequential numbering
SELECT id, name, salary,
       ROW_NUMBER() OVER (ORDER BY salary DESC) as salary_rank
FROM employees;

-- RANK: Ranking with ties
SELECT id, name, salary,
       RANK() OVER (ORDER BY salary DESC) as rank
FROM employees;

-- LAG/LEAD: Previous/next row
SELECT id, order_date, order_total,
       LAG(order_total) OVER (ORDER BY order_date) as prev_order
FROM orders;

-- Running total
SELECT id, order_date, order_total,
       SUM(order_total) OVER (ORDER BY order_date ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW) as running_total
FROM orders;
```

---

## 6. INDEXES

### 6.1 Creating Indexes
```sql
-- Single column index
CREATE INDEX idx_email ON users(email);

-- Composite index (for multi-column queries)
CREATE INDEX idx_dept_salary ON employees(department_id, salary);

-- Unique index
CREATE UNIQUE INDEX idx_email ON users(email);

-- Full-text index (for text search)
CREATE FULLTEXT INDEX idx_description ON products(description);
```

### 6.2 When to Use Indexes
- ✅ Frequently searched columns
- ✅ Foreign key columns
- ✅ Columns used in WHERE, JOIN, ORDER BY
- ✅ Large tables (>10,000 rows)
- ❌ Small tables
- ❌ Columns with few distinct values
- ❌ Columns updated frequently

### 6.3 Index Optimization
```sql
-- Find slow queries
EXPLAIN SELECT * FROM users WHERE email = 'test@example.com';

-- Add index if missing
CREATE INDEX idx_email ON users(email);

-- Verify index usage
EXPLAIN SELECT * FROM users WHERE email = 'test@example.com';
```

---

## 7. TRANSACTIONS

### 7.1 ACID Properties
```sql
-- Start transaction
BEGIN TRANSACTION;

-- Multiple operations
UPDATE accounts SET balance = balance - 100 WHERE id = 1;
UPDATE accounts SET balance = balance + 100 WHERE id = 2;

-- Commit or Rollback
COMMIT;  -- Save changes
-- OR
ROLLBACK;  -- Undo changes
```

### 7.2 Isolation Levels
```sql
-- Read uncommitted (Dirty reads possible)
SET TRANSACTION ISOLATION LEVEL READ UNCOMMITTED;

-- Read committed (Default in most databases)
SET TRANSACTION ISOLATION LEVEL READ COMMITTED;

-- Repeatable read
SET TRANSACTION ISOLATION LEVEL REPEATABLE READ;

-- Serializable (Strictest)
SET TRANSACTION ISOLATION LEVEL SERIALIZABLE;
```

---

## 8. PERFORMANCE OPTIMIZATION

### 8.1 Query Optimization Tips
```sql
-- ❌ Bad: SELECT *
SELECT * FROM users;

-- ✅ Good: Select needed columns
SELECT id, email, name FROM users;

-- ❌ Bad: Multiple subqueries
SELECT * FROM orders WHERE user_id IN (SELECT id FROM users WHERE age > 25);

-- ✅ Good: Use JOIN
SELECT o.* FROM orders o
JOIN users u ON o.user_id = u.id
WHERE u.age > 25;

-- ❌ Bad: Function on indexed column
SELECT * FROM users WHERE YEAR(created_at) = 2024;

-- ✅ Good: Use range query
SELECT * FROM users WHERE created_at >= '2024-01-01' AND created_at < '2025-01-01';

-- ❌ Bad: OR with many conditions
SELECT * FROM users WHERE status = 'active' OR status = 'pending' OR status = 'review';

-- ✅ Good: Use IN
SELECT * FROM users WHERE status IN ('active', 'pending', 'review');
```

### 8.2 Execution Plan Analysis
```sql
-- MySQL
EXPLAIN SELECT * FROM users WHERE email = 'test@example.com';
-- Look for: type (index, ref), rows, possible_keys

-- PostgreSQL
EXPLAIN (ANALYZE, BUFFERS) 
SELECT * FROM users WHERE email = 'test@example.com';

-- SQL Server
SET STATISTICS IO ON;
SELECT * FROM users WHERE email = 'test@example.com';
```

### 8.3 Indexing Strategy
```sql
-- Create composite index for common queries
CREATE INDEX idx_user_orders ON users(created_at, status);

-- Covering index (includes all columns needed)
CREATE INDEX idx_user_cover ON users(email) INCLUDE (name, status);

-- Partial index (for filtered queries)
CREATE INDEX idx_active_users ON users(email) WHERE status = 'active';
```

---

## 9. NORMALIZATION

### 9.1 First Normal Form (1NF)
- No repeating groups
- Atomic values only

```sql
-- ❌ Bad
CREATE TABLE users (
    id INT,
    name VARCHAR(255),
    hobbies VARCHAR(255)  -- Comma-separated
);

-- ✅ Good
CREATE TABLE users (
    id INT PRIMARY KEY,
    name VARCHAR(255)
);

CREATE TABLE hobbies (
    id INT PRIMARY KEY,
    user_id INT FOREIGN KEY,
    hobby VARCHAR(100)
);
```

### 9.2 Second Normal Form (2NF)
- 1NF + non-key attributes depend on entire primary key

### 9.3 Third Normal Form (3NF)
- 2NF + no transitive dependencies

---

## 10. COMMON TABLE EXPRESSIONS (CTE)

```sql
-- Simple CTE
WITH user_orders AS (
    SELECT user_id, COUNT(*) as order_count
    FROM orders
    GROUP BY user_id
)
SELECT u.name, uo.order_count
FROM users u
JOIN user_orders uo ON u.id = uo.user_id;

-- Recursive CTE (hierarchical data)
WITH RECURSIVE category_tree AS (
    SELECT id, name, parent_id FROM categories WHERE parent_id IS NULL
    UNION ALL
    SELECT c.id, c.name, c.parent_id
    FROM categories c
    JOIN category_tree ct ON c.parent_id = ct.id
)
SELECT * FROM category_tree;
```

---

## 11. BACKUP & RECOVERY

```sql
-- MySQL backup
mysqldump -u root -p database_name > backup.sql

-- MySQL restore
mysql -u root -p database_name < backup.sql

-- PostgreSQL backup
pg_dump database_name > backup.sql

-- PostgreSQL restore
psql database_name < backup.sql
```

---

## Interview Tips
- [ ] Know JOIN types thoroughly
- [ ] Can optimize slow queries
- [ ] Understand indexing strategy
- [ ] Know transaction isolation levels
- [ ] Understand normalization
- [ ] Can write complex queries
- [ ] Know window functions
- [ ] Understand execution plans
- [ ] Know when to denormalize
- [ ] Can estimate query performance

