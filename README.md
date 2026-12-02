# EduManage – Student Management System

A Java-based Student Management System built using Core Java, JavaFX, JDBC, MySQL, and Maven.

## Features

- Add new students
- View all student records
- Search students by ID
- Update student details
- Delete student records with confirmation
- Automatically populate form fields when selecting a table row
- Clear form functionality
- Input validation and exception handling
- MySQL database integration using JDBC
- Attractive JavaFX graphical user interface

## Technologies Used

- Java 27
- JavaFX
- MySQL
- JDBC
- Maven
- JUnit 5
- CSS

## Project Architecture

- **App:** JavaFX application and user interface
- **Model:** Student and Person classes
- **DAO:** Database operations
- **Service:** Business logic and validation
- **Util:** Database connection and helper classes
- **Resources:** CSS styling

## Database Configuration

Database Name: `student_management_system`

Database: MySQL

Configure database credentials using Windows Environment Variables:

- `DB_USERNAME`
- `DB_PASSWORD`

## How to Run

Clone the repository and open the project directory.

Run the JavaFX application:

```bash
mvn clean javafx:run
```

Run automated tests:

```bash
mvn clean test
```

## Testing

Automated tests are implemented using JUnit 5.

Latest test result:

**19 tests passed successfully.**

## Author

Mahek Shaikh

## Application Screenshots

### Dashboard
![EduManage Dashboard](screenshots/dashboard.png)