# 💰 Personal Expense Tracker

A full-stack web-based Personal Expense Tracker built with Java, Spring Boot, Spring Data JPA, Spring Security, MySQL, HTML5, CSS3, and JavaScript.

The application allows users to securely manage their income and expenses, track their balance, search and filter transactions, and view expenses by category.

## ✨ Features

### Authentication
- User registration
- User login and logout
- BCrypt password encryption
- Login session management
- Login protection for the dashboard

### Transaction Management
- Add income
- Add expenses
- Edit transactions
- Delete transactions
- User-specific transactions
- Sequential transaction serial numbers

### Dashboard
- Total income calculation
- Total expense calculation
- Automatic balance calculation
- Expense breakdown by category

### Search & Filtering
- Search transactions by category
- Search transactions by description
- Filter by Income / Expense
- Filter transactions by month

### Validation & Security
- Input validation
- Unique username validation
- Password encryption using BCrypt
- Session-based login protection
- User-specific transaction access
- Database credentials stored using environment variables

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application framework |
| Spring Data JPA | Database access |
| Spring Security | Authentication and security |
| MySQL | Database |
| HTML5 | Frontend structure |
| CSS3 | Frontend styling |
| JavaScript | Frontend functionality |
| Maven | Build and dependency management |
| JUnit | Testing |

## 📁 Project Structure

```text
expense-tracker/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/expensetracker/expense_tracker/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
└── .gitignore