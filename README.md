📌 Overview
This is a simple Java-based Student Management System that uses MySQL for database storage.
It allows you to:

Add new students

View student details

Update student information

Delete student records

🛠 Technologies Used
Java (JDK 21)

MySQL (via MySQL Workbench)

JDBC (Java Database Connectivity)

Eclipse IDE

⚙ Setup Instructions
Clone or Download the project.

Open in Eclipse IDE.

Add the MySQL Connector JAR:

Right-click the project → Build Path → Configure Build Path

Go to Libraries → Add External JARs

Select your mysql-connector-java-x.x.x.jar

Create the database in MySQL:

sql
Copy
Edit
CREATE DATABASE student_db;
USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    age INT,
    grade VARCHAR(10)
);
Update your database credentials in DBConnection.java:

java
Copy
Edit
String url = "jdbc:mysql://localhost:3306/student_db";
String user = "root";
String password = "your_password";
▶ How to Run
Run the Main.java file in Eclipse.

Follow the console menu to add/view/update/delete student records.

📂 Project Structure
css
Copy
Edit
Student_management/
│
├── src/
│   ├── main/
│   │   ├── DBConnection.java
│   │   ├── Student.java
│   │   ├── StudentDAO.java
│   │   ├── Main.java
│
├── lib/ (MySQL Connector JAR)
├── README.md
└── .classpath / .project
