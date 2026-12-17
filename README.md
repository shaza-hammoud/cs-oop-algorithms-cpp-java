# Computer Science OOP & Algorithms Toolkit (C++17 & Java)

A foundational **Computer Science & Object-Oriented Programming (OOP)** showcase demonstrating class encapsulation, standard collections, searching, sorting, stacks, queues, and domain modeling in **C++17** and **Java**.

## Contents

### 1. C++17 Implementations (`cpp/`)
- [`cpp/student_records_manager.cpp`](cpp/student_records_manager.cpp)
  - Encapsulated `Student` class with GPA bounds validation (`0.00–4.00`), `StudentRegistry` container using `std::vector`, ID lookup, GPA descending sort, cohort average/top-GPA analytics, and CSV serialization.
- [`cpp/algorithms_toolkit.cpp`](cpp/algorithms_toolkit.cpp)
  - Classic algorithms & data structures with Big-O complexity documentation and self-checking assertions:
    - **Binary Search** (`O(log n)`)
    - **Merge Sort** (`O(n log n)`)
    - **Balanced Brackets Validator** using `std::stack` (`O(n)`)
    - **Print Job Queue Simulator** using `std::queue` (`O(n)`)

### 2. Java OOP Packages (`java/`)
- `java/taskmanager/` (`Priority`, `TaskStatus`, `Task`, `TaskService`, `TaskManagerApp`)
  - Modular task & sprint tracking model using Java `enum` types, immutable task IDs, `LinkedHashMap` / `ArrayList` indexing, status transition guards, and filtering/sorting queries.
- `java/librarydemo/` (`BookItem`, `LibrarySearchDemo`)
  - ISBN catalog indexing with `HashMap`, author keyword lookup, and borrow/return state transitions.

## Compile & Run Instructions

### C++17 (`g++`)
```bash
g++ -std=c++17 -O2 -Wall cpp/student_records_manager.cpp -o student_records_manager
./student_records_manager

g++ -std=c++17 -O2 -Wall cpp/algorithms_toolkit.cpp -o algorithms_toolkit
./algorithms_toolkit
```

### Java 11+ (`javac` & `java`)
```bash
mkdir -p out
javac -encoding UTF-8 -d out java/taskmanager/*.java java/librarydemo/*.java

java -cp out taskmanager.TaskManagerApp
java -cp out librarydemo.LibrarySearchDemo
```
