# Employee Management System

Console application (in-memory data) in Java with Maven and JUnit 5.

## Setup
Requires JDK 25 and Maven 3.8+.

## Test, build, run
    mvn test
    mvn clean package
    java -jar target/employee-management-1.0.0.jar

## Packages (under com.example.ems)
- `model`: Employee data
- `repository`: in-memory storage
- `service`: business rules
- `util`: validation
- `exception`: custom exceptions
- `app`: console menu

## Exceptions
Checked (must be caught or declared with `throws`): `EmployeeNotFoundException`, `DuplicateEmployeeException`.
Unchecked: `InvalidEmployeeException`, `NumberFormatException`.
`Main` shows `try`, `catch`, `finally` and try-with-resources.

## Access control
Fields are `private`, the cross-package API is `public`, and `Main.ask` is a private helper.

## Debugging
Set a breakpoint in `EmployeeService.add`, run `Main` in debug mode, add an employee, then step over and inspect variables.
In a stack trace, read the exception type and message first, then the first line pointing to `com.example.ems`.


