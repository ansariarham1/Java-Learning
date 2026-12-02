# Student Manager

A small console app for managing student records, written in plain Java as part of my MESCO Java learning.

## What it does
- Add, view, search, update marks, and delete students
- Shows the topper, the class average, and a ranking by marks
- Rejects bad input (empty name, marks outside 0-100, duplicate roll numbers, non-numeric input) instead of crashing

## Java concepts used
| Concept | Where |
|---|---|
| Classes, objects, constructors | `Student`, `StudentManager` |
| Encapsulation (private fields, getters/setters, validation) | `Student` |
| `equals`, `hashCode`, `toString` | `Student` |
| Collections (`LinkedHashMap`, `ArrayList`, `List`) | `StudentManager` |
| Custom checked exceptions | `StudentNotFoundException`, `DuplicateStudentException` |
| try/catch, multi-catch, try-with-resources | `Main` |
| Separation of responsibilities | `Main` talks to the user, `StudentManager` holds the logic |

## Project structure
```
student-manager/
├── pom.xml
└── src/main/java/com/mesco/sms/
    ├── Main.java
    ├── Student.java
    ├── StudentManager.java
    ├── StudentNotFoundException.java
    └── DuplicateStudentException.java
```

## How to run
Requires JDK 17 or newer.

**With Maven**
```
mvn package
java -jar target/student-manager-1.0.jar
```

**Without Maven**
```
javac -d out src/main/java/com/mesco/sms/*.java
java -cp out com.mesco.sms.Main
```

## Ideas to extend
- Save and load students from a file (File I/O)
- Add JUnit tests for `Student` and `StudentManager`
- Add an Inventory version using the same structure
