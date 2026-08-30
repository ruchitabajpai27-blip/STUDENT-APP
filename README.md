# Student Management System

A console-based Student Management System built with Java and MySQL. This was my first project working with JDBC and database-driven applications.

## Features
- Add a new student
- View all students
- Search for a student by ID
- Update a student's grade
- Delete a student

## Tech Stack
- Java
- MySQL
- JDBC (MySQL Connector/J)

## How to Run
1. Set up a MySQL database named `student_db` with a `students` table:
```sql
   CREATE TABLE students (
       id INT PRIMARY KEY,
       name VARCHAR(100),
       age INT,
       grade VARCHAR(20)
   );
```
2. Update the `username` and `password` fields in `Main.java` with your own MySQL credentials.
3. Download the MySQL Connector/J `.jar` and place it in a `lib` folder.
4. Compile and run:
