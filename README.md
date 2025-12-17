# University Personnel Management System (Java OOP)

This project is a console-based university personnel management system written
in Java. It models three categories of people in a college — **students**,
**faculty**, and **staff** — and stores them in a single collection using an
inheritance hierarchy rooted at an abstract `Person` class. :contentReference[oaicite:1]{index=1}  

The program was originally developed as a final project for an object-oriented
programming course and has been cleaned up into a standalone example of
inheritance, abstract classes, method overriding, and basic file I/O.

---

## Features

- Add and store information for:
  - **Students** (name, ID, GPA, current credit hours)
  - **Faculty** (name, ID, department, rank)
  - **Staff** (name, ID, department, employment status)
- Print:
  - A **tuition invoice** for any student, including per-credit fees, flat
    fees, and GPA-based discounts.
  - A formatted **information summary** for any faculty or staff member.
- Validate IDs to match the pattern `LetterLetterDigitDigitDigitDigit`
  (e.g., `ab1234`) and prevent duplicate IDs in the system.
- Menu-driven text interface with input validation and error handling.
- On exit, optionally generate a **report.txt** file summarizing all people
  currently in the system, with students sorted by GPA or by name.

---

## Object-Oriented Design

The project demonstrates a simple inheritance hierarchy:

- `abstract class Person`
  - Common state and behavior for everyone (name, ID, base validation).
  - Declares an abstract method `print()` that each subclass overrides to
    display its own formatted information or invoice.

- `class Student extends Person`
  - Additional fields: `gpa`, `creditHours`.
  - Implements a `print()` method that produces a tuition invoice including:
    - Tuition per credit hour
    - Administrative fee
    - Optional 25% discount when `gpa >= 3.85`.

- `abstract class Employee extends Person`
  - Shared state for employees (e.g., department).

- `class Faculty extends Employee`
  - Additional fields: `rank` (Professor or Adjunct).
  - Overrides `print()` to show department and rank.

- `class Staff extends Employee`
  - Additional fields: `status` (Full Time or Part Time).
  - Overrides `print()` to show department and status.

All `Student`, `Faculty`, and `Staff` objects are stored together in a single
collection typed as `Person`, demonstrating polymorphic behavior when calling
`print()`.

---

## Data Structures and Sorting

- Uses a single array or collection (e.g., `ArrayList<Person>`) to hold all
  people in the system.
- When generating the final report, students can be sorted:
  - By **descending GPA**, or
  - By **descending name**.
- Sorting is implemented using `Comparable` or `Comparator` to show how Java
  interfaces integrate with collections.

---

## Tuition Invoice Logic (Student)

- Tuition cost: `236.45` per credit hour.
- Administrative fee: flat `$52`.
- If a student’s GPA is **3.85 or higher**, a **25% discount** is applied to
  the total.
- The invoice format includes:
  - Student name and ID
  - Credit hours and per-credit rate
  - Fees and total payment
  - Discount amount (if any)

---

## User Interface and Error Handling

The main menu loop lets the user:

1. Enter faculty information  
2. Enter student information  
3. Print a student tuition invoice  
4. Print faculty information  
5. Enter staff information  
6. Print staff information  
7. Delete a person by ID  
8. Exit and optionally create the report file  

The program validates:

- Menu selections
- ID format and uniqueness
- Department names (Mathematics, Engineering, English)
- Faculty rank (Professor, Adjunct)
- Staff status (Full Time, Part Time)

Invalid input produces clear error messages and prompts the user to try again.

---

## How to Run

Compile and run from the command line:

```bash
javac FinalProject.java
java FinalProject
