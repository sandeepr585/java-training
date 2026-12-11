# Java Training Repository

This repository contains my Java programming practice and project work.

---

# Employee Management System

Console application (in-memory data) in Java with Maven and JUnit 5.

## Setup
Requires JDK 25 and Maven 3.8+.

## Test, Build, Run
```bash
mvn test
mvn clean package
java -jar target/employee-management-1.0.0.jar
```

## Packages (under com.example.ems)
- `model`: Employee data
- `repository`: In-memory storage
- `service`: Business rules
- `util`: Validation
- `exception`: Custom exceptions
- `app`: Console menu

## Exceptions
Checked (must be caught or declared with `throws`): `EmployeeNotFoundException`, `DuplicateEmployeeException`.

Unchecked: `InvalidEmployeeException`, `NumberFormatException`.

`Main` shows `try`, `catch`, `finally` and try-with-resources.

## Access Control
Fields are `private`, the cross-package API is `public`, and `Main.ask` is a private helper.

## Debugging
Set a breakpoint in `EmployeeService.add`, run `Main` in debug mode, add an employee, then step over and inspect variables.

In a stack trace, read the exception type and message first, then the first line pointing to `com.example.ems`.

---

# Java Beginner Programs

## About the Project
This project contains 10 basic Java programs that I completed as part of my Java programming practice. The main purpose of this project is to understand Java basics and improve my programming skills.

## Topics Covered
- Variables and Data Types
- Operators
- Input and Output
- Type Conversion
- If-Else and Switch Statements
- For, While and Do-While Loops
- Methods
- Arrays
- Collections

## Programs
1. Addition of two numbers
2. Check whether a number is even or odd
3. Find the largest of three numbers
4. Check leap year
5. Multiplication table
6. Factorial of a number
7. Check prime number
8. Reverse a number
9. Find the largest and smallest elements in an array
10. Find the sum of array elements

## Requirements
- Java JDK 21
- Visual Studio Code
- Java Extension Pack

## Installation and Setup
I have installed and run the programs through VS Code.

## What I Learned
While doing this project, I learned how to write Java programs, use different data types, work with operators, conditions and loops, create methods, and perform operations on arrays and collections.

This practice helped me improve my basic Java programming knowledge.