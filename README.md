# Banking Management System (Core Java)

A simple, menu-driven command-line **Banking Management System** built using **Core Java** fundamentals and Object-Oriented Programming (OOP) with in-memory storage.

## Features

1. **Create Bank Account** — Creates an account with a unique positive account number, non-empty customer name, and non-negative initial deposit.
2. **Check Account Details** — Displays account number, customer name, and current balance.
3. **Check Balance** — Verifies the account number and displays the current balance.
4. **Deposit Money** — Validates positive deposit amounts, updates balance, and records the transaction.
5. **Withdraw Money** — Validates positive withdrawal amounts, checks sufficient balance, updates balance, and records the transaction.
6. **Transaction History** — Displays each account's transactions (`Deposit` / `Withdrawal`, amount, and details) in chronological order.
7. **Exit** — Closes the scanner and terminates the application cleanly.

## Project Structure

```text
BankingManagementSystem/
├── Main.java          # CLI menu, Scanner input, switch-case navigation, try-catch handling
├── Bank.java          # Manages ArrayList<Account>, lookup, and banking operations
├── Account.java       # Encapsulates balance, deposit/withdraw rules, and ArrayList<Transaction>
└── Transaction.java   # Stores immutable transaction type, amount, and details
```

## Core Java Concepts Used

- **Classes & Objects** (`Main`, `Bank`, `Account`, `Transaction`)
- **Constructors** for validated initialization of accounts, transactions, and bank storage
- **Encapsulation** (`private` fields, read-only getters, balance modified only via `deposit()` and `withdraw()`)
- **Collections (`ArrayList`)** for storing accounts and per-account chronological transaction history
- **Exception Handling (`try-catch`)** handling `NumberFormatException` and `IllegalArgumentException` cleanly without crashing
- **Console I/O (`Scanner`)** and control flow (`while`, `for`, `switch-case`, `if-else`)

## How to Compile and Run

Prerequisites: **Java JDK** (tested on **Eclipse Temurin JDK 25 LTS**).

```bash
cd BankingManagementSystem
javac *.java
java Main
```

> **Note:** This project uses in-memory storage (`ArrayList`) only—all account and transaction data resets when the application exits.
