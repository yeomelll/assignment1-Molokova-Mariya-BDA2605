# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
My project is a Java console program that works with students and a course.It has three classes:Student,Course and Main.The program creates students,changes their GPA and credits,adds them to a course,and calculates the average GPA,the student with the most credits,the top student by GPA,the number of honors students and the total credits. In my project I used the following topics:variables and data types,conditions (if),loops (for),arrays,constructors,getters and setters,and composition between classes.

## B. Class Descriptions

### Student
- **Fields (private):** name,id,major,gpa,credits
- **Constructor:** Student(name,id,major) sets gpa=0.0 and credits=0
- **Methods:**
  - getters and setters for all fields (setters check that GPA is from 0.0 to 4.0 and credits are not negative)
  - addCredits(int c) increases credits
  - updateGPA(double newGPA) sets the GPA
  - isHonors() returns true if GPA is 3.5 or higher
  - toString() returns the student information as text

### Course
- **Fields (private):** courseName,instructor,students[ ] (array of Student objects)
- **Constructor:** Course (courseName,instructor,size) creates the array of the given size
- **Methods:**
  - addStudent(Student s,int index) puts a student into the array (checks null and wrong index)
  - courseAverageGPA() calculates the average GPA
  - highestCreditStudent() returns the student with the most credits
  - toString() returns a short course summary
- **Composition:** a Course contains an array of Student objects,so the course "has" students.

### Main
Creates an array of 5 students,changes their GPA and credits,prints them,creates a course,
and uses three static methods: getTopStudent,countHonors,totalCredits.
It also shows error handling(wrong index,wrong GPA,negative credits).

## C. How to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output1.png)

## E. Reflection
While doing this project, I learned how to create private classes, getters and setters. I also learned how to use arrays in Java and how to use two classes together (for example Course class contains Student class). I learned how to use and connect Git and Github as well.
For me, the hardest part was to understand how to connect Git to this application and sometimes I faced difficulties with the task, specifically how to use getters and setters. However, this assignment made me understand how important setters and getters actually are, for example in my code they check the GPA, so the wrong data couldn’t be saved. OOP is useful for organizing code and making it easier to write.
