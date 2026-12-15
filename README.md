# Hostel Management System

## Project Overview
The Hostel Management System is a Java-based REST API application developed using Spring Boot. It helps manage student hostel records efficiently by providing CRUD (Create, Read, Update, Delete) operations.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Postman
- Eclipse IDE

## Features
- Add new student records.
- Retrieve all student records.
- Search for a student using Student ID.
- Update existing student details.
- Delete student records by ID.
- Store and manage student information using MySQL.

## Project Structure

```text
hostelmanagement
 ├── src/main/java
 │    └── com.shaiks.hostelmanagement
 │         ├── controller
 │         │    └── HostelController.java
 │         ├── model
 │         │    └── StudentHostel.java
 │         ├── repo
 │         │    └── HotelRepo.java
 │         ├── service
 │         │    ├── HostelService.java
 │         │    └── HostelServiceImpl.java
 │         └── HostelmanagementApplication.java
 │
 ├── src/main/resources
 │    └── application.properties
 │
 ├── src/test
 ├── pom.xml
 └── README.md
```

## Database Configuration

- Database: MySQL
- Database Name: `vcube`
- ORM: Hibernate

Configure your database username and password using environment variables before running the application.

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/Hostel/getAllStudents` | Retrieve all students |
| POST | `/Hostel/create` | Add a new student |
| GET | `/Hostel/getStudent/{studentId}` | Retrieve student by ID |
| PUT | `/Hostel/updatestudent/{id}` | Update student details |
| DELETE | `/Hostel/deletedbyId/{studentId}` | Delete student by ID |

## How to Run the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/mahammadshaiksk-bit/HostelManagement.git
   ```
2. Import the project into Eclipse as an existing Maven project.
3. Create a MySQL database named `vcube`.
4. Configure database credentials using environment variables.
5. Run `HostelmanagementApplication.java` as a Spring Boot application.
6. Test the REST API endpoints using Postman.

## Author
**Mahammad Shaik**

GitHub: [mahammadshaiksk-bit](https://github.com/mahammadshaiksk-bit)

## License
This project is developed for learning and educational purposes.