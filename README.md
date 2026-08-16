# Smart Expense Tracker

A Java console-based expense management application that stores and
retrieves expense information using MySQL and JDBC.

## Features

- Add Expense
- View All Expenses
- View Total Expense
- View Expense by Category
- Delete Expense
- MySQL database connectivity
- Persistent expense storage

## Technologies Used

- Java
- MySQL
- JDBC
- Maven
- Visual Studio Code

## Project Structure

SmartExpenseTracker
│
├── src
│   └── main
│       └── java
│           ├── Main.java
│           └── database
│               └── DatabaseConnection.java
│
├── pom.xml
├── README.md
└── .gitignore

## Database

Database Name:

expense_tracker

Table Name:

expenses

### Table Columns

| Column | Type | Description |
|---|---|---|
| id | INT | Unique expense ID |
| description | VARCHAR(100) | Expense description |
| amount | DECIMAL(10,2) | Expense amount |
| category | VARCHAR(50) | Expense category |
| expense_date | DATE | Date of expense |

## How to Run

### 1. Start MySQL

Make sure your MySQL server is running.

### 2. Create the Database

Create the `expense_tracker` database and `expenses` table in MySQL.

### 3. Configure Database Connection

Open:

`src/main/java/database/DatabaseConnection.java`

Set your MySQL username and password.

### 4. Compile the Project

```bash
mvn compile