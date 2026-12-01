# Student-Grades-Management-System
# Student Grades Management System

## About the Project

The **Student Grades Management System** is a Java-based university assignment developed for the practical part of the **Data Structures** course.

The project provides a simple menu-driven program for managing student records and grades. It allows users to add, display, search for, and remove student records, as well as perform basic statistical operations on student grades.

The project demonstrates the use of Java programming concepts, object-oriented programming, arrays, and a generic data structure called `ArrayBag`.

## Project Objectives

- Practice implementing and using data structures in Java.
- Apply object-oriented programming concepts.
- Work with generic classes.
- Manage student records using arrays.
- Perform searching, deletion, and statistical operations.

## Features

- **Add Student:** Add a new student record containing a student ID, name, and grade.
- **Display Students:** Display all stored student records.
- **Search:** Search for a student using their student ID.
- **Remove Student:** Remove a student record using the student's ID.
- **Record Count:** Display the total number of student records.
- **Grade Statistics:** Calculate the average, highest, and lowest grades.
- **Grade Categories:** Display the number of students in each grade category.
- **Grade Frequency:** Check how many times a specific grade appears in the records.
- **Input Validation:** Check student IDs, names, and grade ranges to prevent invalid records and duplicate IDs.

## Grade Categories

Students are classified according to their grades:

| Category | Grade Range |
|---|---|
| Fail | 0–59 |
| Pass | 60–69 |
| Good | 70–79 |
| Very Good | 80–89 |
| Excellent | 90–100 |

## Data Structures Used

### Generic ArrayBag

The project includes a generic `ArrayBag<T>` class implemented using an array.

The class supports several operations:

- `add()` – Adds an item to the bag.
- `contains()` – Checks whether an item exists.
- `frequencyOf()` – Counts how many times an item appears.
- `remove()` – Removes an item from the bag.
- `size()` – Returns the number of entries.
- `isEmpty()` – Checks whether the bag is empty.

The array capacity can grow dynamically when the bag reaches its current capacity.

## Project Structure

```text
Student-Grades-Management-System/
│
├── Student Grades Management System/
│   ├── ArrayBag.java
│   ├── Student.java
│   └── main.java
│
├── README.md
└── .gitignore
```

## Classes Description

### ArrayBag.java

Implements a generic bag data structure using an array. It provides operations for adding, removing, searching, and counting items.

### Student.java

Defines the `Student` class, which stores:

- Student ID
- Student Name
- Grade

It also includes getters and a setter for the student's grade.

### main.java

Contains the main program and the menu-driven interface used to manage student records and perform operations.

## Technologies

- Java
- Object-Oriented Programming (OOP)
- Generic Classes
- Arrays
- Data Structures

## Academic Context

This project was developed as an assignment for the practical part of the Data Structures course at university.

---

*This project is part of my academic learning journey in Java and Data Structures.*
