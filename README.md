
# Employee Management Service

A RESTful backend application developed using Java and Spring Boot to manage employee records efficiently. The application provides CRUD operations, department-based filtering and percentage-based salary increments through REST APIs.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Postman
- IntelliJ IDEA
- Git and GitHub

## Project Objectives

- Develop RESTful APIs using Spring Boot.
- Perform CRUD operations on employee records.
- Implement database persistence using Spring Data JPA.
- Apply Java object-oriented programming concepts.
- Implement employee filtering using Java Stream API.
- Understand HTTP methods and client-server communication.
- Test REST API endpoints using Postman.

## Features

- Add a new employee.
- Retrieve all employee records.
- Retrieve an employee by ID.
- Update employee information.
- Delete an employee.
- Filter employees by department.
- Increase employee salary by a specified percentage.
- Store and manage employee data using a database.

## Application Architecture

```text
Client / Postman
       |
       v
REST Controller
       |
       v
Business Logic
       |
       v
Data Access Layer
       |
       v
Database
```

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|-------------|----------|-------------|
| POST | /employee | Create a new employee |
| GET | /employee | Retrieve all employees |
| GET | /employee/{id} | Retrieve employee by ID |
| PUT | /employee/{id} | Update employee details |
| DELETE | /employee/{id} | Delete an employee |
| GET | /employee/department/{department} | Filter employees by department |
| PUT | /employee/salary/{id}?percenatage=10 | Increase employee salary by 10% |

## Employee Data Model

| Field | Data Type | Description |
|-------|-----------|-------------|
| id | int | Unique employee identifier |
| name | String | Employee name |
| department | String | Employee department |
| salary | double | Employee salary |

## Sample API Requests

### 1. Create Employee

**Method:** POST

**URL:** http://localhost:8080/employee

**Request Body:**

```json
{
    "id": 101,
    "name": "Rohan Sharma",
    "department": "IT",
    "salary": 45000
}
```

### 2. Retrieve All Employees

**Method:** GET

**URL:** http://localhost:8080/employee

**Example Response:**

```json
[
    {
        "id": 101,
        "name": "Rohan Sharma",
        "department": "IT",
        "salary": 45000
    },
    {
        "id": 102,
        "name": "Amit Kumar",
        "department": "HR",
        "salary": 40000
    }
]
```

### 3. Retrieve Employee by ID

**Method:** GET

**URL:** http://localhost:8080/employee/101

### 4. Update Employee

**Method:** PUT

**URL:** http://localhost:8080/employee/101

```json
{
    "id": 101,
    "name": "Rahul Sharma",
    "department": "IT",
    "salary": 50000
}
```

### 5. Delete Employee

**Method:** DELETE

**URL:** http://localhost:8080/employee/101

### 6. Filter Employees by Department

**Method:** GET

**URL:** http://localhost:8080/employee/department/IT

### 7. Increment Employee Salary

**Method:** PUT

**URL:** http://localhost:8080/employee/salary/101?percenatage=10

Example:

- Current Salary: 45,000
- Increment Percentage: 10%
- Increment Amount: 4,500
- Updated Salary: 49,500

## Database

The application uses H2 Database for lightweight database integration during development.

Spring Data JPA and Hibernate simplify database operations and object-relational mapping.

The database configuration is available in:

```text
src/main/resources/application.properties
```

If the H2 Console is enabled, it can be accessed at:

```text
http://localhost:8080/h2-console
```

Use the JDBC URL and credentials configured in the application properties.

## Getting Started

### Prerequisites

- Java JDK compatible with the project's pom.xml
- Maven or Maven Wrapper
- IntelliJ IDEA or another Java IDE
- Git
- Postman

### Step 1: Clone the Repository

```bash
git clone https://github.com/ajit-nishad/employee-management-service.git
```

### Step 2: Navigate to the Project

```bash
cd employee-management-service
```

### Step 3: Open the Project

Open the project in IntelliJ IDEA and allow Maven to download the required dependencies.

### Step 4: Build the Application

```bash
mvn clean install
```

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

Alternatively, run the main Spring Boot application class directly from IntelliJ IDEA.

### Step 6: Access the Application

```text
http://localhost:8080/employee
```

## API Testing

The REST API endpoints can be tested using Postman.

Testing scenarios include:

- Creating employee records.
- Retrieving employee information.
- Updating existing records.
- Deleting employee records.
- Filtering employees by department.
- Verifying salary increment calculations.

## Concepts Demonstrated

- Object-Oriented Programming
- REST API Development
- Spring Boot Annotations
- Dependency Injection
- Java Collections Framework
- Lambda Expressions
- Java Stream API
- Spring Data JPA
- Hibernate ORM
- Database Integration
- HTTP Request and Response Handling
- JSON Data Processing
- Maven Dependency Management
- Git Version Control

## Future Enhancements

- DTO implementation
- Input validation
- Global exception handling
- Swagger and OpenAPI documentation
- Spring Security and JWT authentication
- Role-based access control
- MySQL database integration
- Pagination and sorting
- JUnit and Mockito testing
- React frontend integration
- Docker containerization
- CI/CD using GitHub Actions

## Learning Outcomes

This project demonstrates practical knowledge of Java backend development, RESTful web services, database integration and employee management operations using Spring Boot.

It was developed as a hands-on learning project to strengthen backend development skills and understand real-world application development.

## Author

**Ajit Nishad**

Aspiring Java Backend Developer

GitHub: [ajit-nishad](https://github.com/ajit-nishad)

