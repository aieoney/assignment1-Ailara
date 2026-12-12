# Assignment 1

## A. Project Overview
This project is a Java program for managing students and a course.
It uses the Student, Course, and Main classes.
The program stores student information, calculates GPA and credits,
and finds honors students and the student with the highest GPA.

The project practices classes, objects, constructors, methods,
encapsulation, arrays, loops, and conditional statements.

## B. Class Descriptions

### Student
The Student class stores a student's name, ID, major, GPA, and credits.
Its constructor accepts the name, ID, and major. GPA and credits start at zero.
Getters and setters access and update the private fields.
Other methods add credits, update GPA, check honors status, and return
a text description of a student.

### Course
The Course class stores a course name, instructor, and an array of students.
It demonstrates composition because a Course contains Student objects.
Its methods add students, calculate the average GPA, and find the student
with the most credits.

### Main
The Main class creates five students, updates their GPA and credits,
adds them to a course, and prints the results. It also processes the
student array to find the top GPA, count honors students, and sum credits.

## C. Compile and Run
Open a terminal in the `src` folder and run:
javac *.java
java Main

## D. Screenshots

![Program output](docs/screenshots/program-output.png)