# Student 17 - FSD-II Practical Exam

## Program 1 (E03): Display and Search Student Records Using JDBC

Folder: `Student17_P1`

Develop a JDBC console program that retrieves all records from a Student table and displays them in a readable format. Add an option to search for a student by roll number using PreparedStatement and ResultSet. If no matching record exists, display an appropriate message. Use try-with-resources for JDBC resources and handle SQL exceptions.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.

## Program 2 (H03): Employee Management System Using JDBC DAO and Batch Processing

Folder: `Student17_P2`

Develop a console-based Employee Management System using Java, JDBC, MySQL and the DAO pattern. Create Employee model and EmployeeDAO classes with add, list, find-by-ID, update and delete methods. Provide a menu-driven interface and an option to insert multiple employees using addBatch() and executeBatch(). Use PreparedStatement, validate data, handle missing employees, and keep SQL statements inside the DAO layer.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.
