# 💰 Smart Expense Tracker

A Java-based console application for managing personal expenses using
MySQL and JDBC. The application allows users to add, view, calculate,
categorize, and delete expenses through a simple menu-driven interface.

## 📌 Project Overview

Smart Expense Tracker is a beginner-friendly database application built
using Java, JDBC, MySQL, and Maven.

The application stores expense information in a MySQL database and
provides CRUD-based operations through a command-line interface.

## ✨ Features

- ➕ Add a new expense
- 📋 View all expenses
- 💰 Calculate total expenses
- 📊 View expenses by category
- 🗑️ Delete an expense
- 🗄️ Store data permanently in MySQL
- 🔐 Use environment variables for database password
- 🧩 Maven-based project structure

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Application development |
| JDBC | Database connectivity |
| MySQL | Data storage |
| Maven | Build and dependency management |
| Git | Version control |
| GitHub | Source code hosting |
| VS Code | Development environment |

## 🗂️ Project Structure

```text
SmartExpenseTracker/
│
├── src/
│   └── main/
│       └── java/
│           ├── Main.java
│           └── database/
│               └── DatabaseConnection.java
│
├── pom.xml
├── README.md
├── .gitignore
└── target/

## ⚙️ Database Configuration

The application uses MySQL with JDBC.

### 1. Create the Database

Open MySQL and run:

```sql
CREATE DATABASE expense_tracker;

USE expense_tracker;
```

Create the `expenses` table:

```sql
CREATE TABLE expenses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    description VARCHAR(255),
    amount DOUBLE,
    category VARCHAR(100),
    expense_date DATE
);
```

### 2. Configure Database Password

The application reads the MySQL password from the `DB_PASSWORD` environment variable.

#### Windows PowerShell

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

If your MySQL account has no password:

```powershell
$env:DB_PASSWORD=""
```

The MySQL username is configured as `root` in `DatabaseConnection.java`.

## ▶️ How to Run

Compile the project:

```powershell
mvn compile
```

Run the application:

```powershell
mvn exec:java "-Dexec.mainClass=Main"
```

The application will display a menu where you can:

1. Add Expense
2. View All Expenses
3. View Total Expense
4. View Expense by Category
5. Delete Expense
6. Exit