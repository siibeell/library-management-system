# Library Management System

A web-based Library Management System developed using Spring Boot and PostgreSQL.  
This project was created as a group project for a university course and demonstrates a complete CRUD-based library automation system with role-based access.

---

## Features

- Role-based login system (Admin, Library Staff, Member)
- Book management (add, list, delete, search)
- Author, category, publisher and location management
- Announcement system
- Member panel with favorite books
- Admin panel for system management
- RESTful API architecture
- Responsive user interface built with HTML, CSS and JavaScript

---

## Technologies Used

Backend:
- Java 17
- Spring Boot
- Spring Data JPA
- Maven

Frontend:
- HTML5
- CSS3
- JavaScript (Vanilla JS)

Database:
- PostgreSQL
- PL/pgSQL

---

## User Roles

Admin:
- Manage administrators
- Manage announcements
- Manage categories and authors

Library Staff:
- Manage books
- Manage publishers, locations and members

Member:
- View and search books
- Add and remove favorite books

---

## How to Run the Project

Prerequisites:
- Java 17 or higher
- PostgreSQL
- Maven or Maven Wrapper

Steps:
1. Clone the repository:
   git clone https://github.com/siibeell/library-management-system.git

2. Configure the database connection in application.properties:
   spring.datasource.url=jdbc:postgresql://localhost:5432/your_database_name  
   spring.datasource.username=your_username  
   spring.datasource.password=your_password  

3. Run the application:
   ./mvnw spring-boot:run  
   (Windows users can use: mvnw.cmd spring-boot:run)

4. Open the application in your browser:
   http://localhost:8080/login.html

---

## Project Type

- Group Project
- Developed for a university course
- Focused on database management systems and web technologies

---

## License

This project is for educational purposes.
