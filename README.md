# Personal Expense Tracker

A web-based Personal Expense Tracker built using Java, Spring Boot, Spring Data JPA, Spring Security, MySQL, HTML, CSS, and JavaScript.

## Features

- User registration
- User login and logout
- Login protection
- User-specific transactions
- Add income
- Add expenses
- Edit transactions
- Delete transactions
- Automatic income calculation
- Automatic expense calculation
- Automatic balance calculation
- Expense breakdown by category
- Search transactions by category or description
- Filter transactions by income or expense
- Filter transactions by month
- Input validation
- Sequential transaction serial numbers

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL
- HTML5
- CSS3
- JavaScript
- Maven

## Project Structure

```text
expense-tracker/
|
+-- src/
|   +-- main/
|   |   +-- java/
|   |   |   +-- com/expensetracker/expense_tracker/
|   |   |       +-- config/
|   |   |       +-- controller/
|   |   |       +-- entity/
|   |   |       +-- repository/
|   |   |       +-- service/
|   |   |
|   |   +-- resources/
|   |       +-- static/
|   |       +-- templates/
|   |       +-- application.properties
|   |
|   +-- test/
|
+-- pom.xml
+-- mvnw
+-- mvnw.cmd
+-- README.md
+-- .gitignore
```

## Database Configuration

The application uses MySQL.

Create the database:

```sql
CREATE DATABASE expense_tracker;
```

Database credentials are configured using environment variables:

```properties
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

Do not commit database passwords or other sensitive credentials to GitHub.

## How to Run

### 1. Clone the repository

```bash
git clone git@github.com:HEMAVARDHAN-09/personal-expense-tracker.git
```

### 2. Configure environment variables

PowerShell:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

Replace `YOUR_MYSQL_PASSWORD` with your MySQL password.

### 3. Build the project

```powershell
.\mvnw.cmd clean compile
```

### 4. Run the application

```powershell
.\mvnw.cmd spring-boot:run
```

### 5. Open the application

Open:

```text
http://localhost:8080
```

## Application

The application provides a dashboard where users can:

- View total income
- View total expenses
- View current balance
- Add transactions
- Edit transactions
- Delete transactions
- Search transactions
- Filter transactions
- View expenses by category

## Security

The project uses Spring Security for authentication and login protection.

Database credentials are stored through environment variables and are excluded from version control.

## Future Improvements

- Monthly expense charts
- Budget management
- Export transactions to CSV/PDF
- Dashboard charts
- Expense notifications
- REST API
- Cloud deployment

## Author

**Hemavardhan Reddy Nossam**

GitHub: **HEMAVARDHAN-09**