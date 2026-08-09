# Student Record Management System (Java Console App)

A simple, menu-driven **console-based Student Record Management System** built in core Java.
This project was created to practice and demonstrate fundamental **Data Structures and Algorithms (DSA)**
concepts alongside basic **Object-Oriented Programming (OOP)** in Java — no external libraries,
databases, or GUI frameworks used.

## Features

- Add a student record
- View all student records
- Search for a student by ID (Linear Search)
- Sort students by marks (Bubble Sort)
- Update student details
- Delete a student record
- View/process a queue of pending operations
- Basic input validation to prevent crashes on invalid input

## Data Structures & Algorithms Used

| Concept        | Where it's used                                             | Purpose |
|----------------|---------------------------------------------------------------|---------|
| `ArrayList`    | Main storage for all `Student` objects                       | Dynamic array-based storage of records |
| Linear Search  | `findIndexById()` method                                      | Locate a student by ID for search/update/delete |
| Bubble Sort    | `sortByMarks()` method                                         | Sort students by marks (manually implemented, no `Collections.sort()`) |
| `Queue` (LinkedList) | `operationQueue`                                        | Tracks pending operations in FIFO order |
| `Stack`        | `deletedStudentsStack`                                        | Keeps history of deleted students in LIFO order |

### Time Complexity

- **Linear Search:** O(n) worst case, O(1) best case
- **Bubble Sort:** O(n²) worst/average case, O(n) best case (optimized with a `swapped` flag)
- **ArrayList add:** O(1) amortized
- **ArrayList remove (by index):** O(n) due to element shifting
- **Queue add/poll:** O(1)
- **Stack push/peek:** O(1)

## Project Structure

```
StudentRecordManagementSystem/
│
├── src/
│   ├── Student.java                       # Student model class (OOP)
│   └── StudentRecordManagementSystem.java # Main class with menu & DSA logic
│
└── README.md
```

## How to Run

1. Make sure Java (JDK 8+) is installed on your machine.
2. Open a terminal in the `src` folder.
3. Compile the program:
   ```bash
   javac Student.java StudentRecordManagementSystem.java
   ```
4. Run the program:
   ```bash
   java StudentRecordManagementSystem
   ```
5. Use the on-screen menu (1–8) to interact with the system.

## Sample Operations to Demonstrate

1. Add a student — ID: `101`, Name: `Aarav Sharma`, Age: `20`, Course: `CSE`, Marks: `78.5`
2. Add another student — ID: `102`, Name: `Priya Verma`, Age: `21`, Course: `IT`, Marks: `65.0`
3. Search for student with ID `101` (demonstrates Linear Search)
4. Sort all students by marks (demonstrates Bubble Sort)
5. Delete student with ID `102`, then view the Waiting Queue to see the operation log and the deleted-student stack in action

## Notes

- All sorting and searching logic is implemented **manually** (no `Collections.sort()` or `Arrays.sort()`) to demonstrate DSA understanding.
- The project intentionally avoids advanced Java features, frameworks, or databases to keep it beginner-friendly and interview-ready.

## Author

Add your name here before uploading to GitHub.
