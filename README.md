# Student Grade Manager

## Description
Project is about managing student grades, it utilizes core java in every aspect no external libraries are used.

## How to Run
1. Clone the repository
2. Open in IntelliJ or any Java IDE
3. Make sure java 17 is installed
4. Run Main.java

## Concepts Demonstrated
1. HashMap for O(1) student lookup by id
2. Java Streams - filter,map,sorted,collect,groupingBy,partitioningBy,average,min,max
3. Custom exception handling
4. Optional for null safe retrieval
5. Unmodifiable collections for defensive programming
6. Java data structures Map and List
7. equals() and hashCode() override based on id field
8. SOLID principles - Single Responsibility applied across whole project
9. Utility class pattern with private constructor
10. Validations for add and remove

## Features
App shows students
statistics: Top Student, Passing Students, Failing Students, Students sorted by average, Grade Distribution.

## Project Structure
```
student-grade-manager/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── studentmanager/
│                   ├── Main.java
│                   ├── model/
│                   │   └── Student.java
│                   ├── exception/
│                   │   ├── InvalidGradeException.java
│                   │   └── StudentNotFoundException.java
│                   ├── service/
│                   │   └── StudentService.java
│                   └── util/
│                       └── GradeUtil.java
├── pom.xml
└── README.md
```

## Technologies
Java 17, Maven

## What I Learned
This project helped me consolidate and apply Java Core concepts
I had learned theoretically — particularly around streams,
collections internals, and applying SOLID principles
without a framework doing the heavy lifting.