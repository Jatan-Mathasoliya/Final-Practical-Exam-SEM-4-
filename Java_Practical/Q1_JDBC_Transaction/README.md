# Q1 - JDBC Bank Transaction

This is a simple student-style program to demonstrate JDBC transactions.

Database: `lenden`
Table: `accounts (account_number INT, name VARCHAR, balance DOUBLE)`

Steps to run:

1. Create database and table (example for MySQL):

```sql
CREATE DATABASE lenden;
USE lenden;
CREATE TABLE accounts (
  account_number INT PRIMARY KEY,
  name VARCHAR(100),
  balance DOUBLE
);
-- insert example rows
INSERT INTO accounts VALUES (101, 'Alice', 5000);
INSERT INTO accounts VALUES (102, 'BankAcc', 1000);
```

2. Edit `db.properties` and set your DB `url`, `user`, `password`.

3. Compile and run (add JDBC driver to classpath, e.g. MySQL Connector/J):

Windows example:
```
javac BankTransaction.java
java -cp .;mysql-connector-java-8.0.XX.jar BankTransaction
```

4. Follow prompts to enter account number and amount.

Notes:
- Uses `setAutoCommit(false)`, `commit()` and `rollback()`.
- If the source account has insufficient balance, transaction is rolled back.
