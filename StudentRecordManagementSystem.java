import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

/**
 * StudentRecordManagementSystem.java
 * Console-based menu-driven application demonstrating core DSA concepts:
 *   - ArrayList  -> primary storage for student records
 *   - Linear Search -> used for finding a student by ID
 *   - Bubble Sort   -> used for sorting students by marks
 *   - Queue         -> used to track/process pending operations (FIFO)
 *   - Stack         -> used to keep a history of deleted students (LIFO)
 */
public class StudentRecordManagementSystem {

    // ArrayList used as the primary storage for student records.
    // Add -> O(1) amortized, Access by index -> O(1), Search -> O(n)
    private static ArrayList<Student> studentList = new ArrayList<>();

    // Queue (FIFO) used to hold a log of operations "waiting" to be processed.
    // LinkedList is used here because it implements the Queue interface.
    private static Queue<String> operationQueue = new LinkedList<>();

    // Stack (LIFO) used to store recently deleted students, like an undo history.
    private static Stack<Student> deletedStudentsStack = new Stack<>();

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: searchStudent(); break;
                case 4: sortByMarks(); break;
                case 5: updateStudent(); break;
                case 6: deleteStudent(); break;
                case 7: displayQueueAndProcess(); break;
                case 8: System.out.println("Exiting... Goodbye!"); break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 8);
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Student Record Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student (by ID)");
        System.out.println("4. Sort Students by Marks (Bubble Sort)");
        System.out.println("5. Update Student Details");
        System.out.println("6. Delete Student");
        System.out.println("7. Display Waiting Queue (Pending Operations)");
        System.out.println("8. Exit");
    }

    // ---------------- ADD ----------------
    private static void addStudent() {
        int id = readInt("Enter Student ID: ");
        if (findIndexById(id) != -1) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        int age = readInt("Enter Age: ");
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        double marks = readDouble("Enter Marks: ");

        Student student = new Student(id, name, age, course, marks);
        studentList.add(student); // ArrayList insertion at the end - O(1) amortized
        operationQueue.add("ADD - ID " + id); // log this operation into the queue
        System.out.println("Student added successfully.");
    }

    // ---------------- VIEW ----------------
    private static void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : studentList) { // simple O(n) traversal of the ArrayList
            System.out.println(s);
        }
    }

    // ---------------- SEARCH (Linear Search) ----------------
    // Linear Search checks each element one by one until a match is found.
    // Time Complexity: O(n) worst case, O(1) best case.
    private static void searchStudent() {
        int id = readInt("Enter Student ID to search: ");
        int index = findIndexById(id);
        operationQueue.add("SEARCH - ID " + id);
        if (index == -1) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student found: " + studentList.get(index));
        }
    }

    // Reusable linear search helper used by search/update/delete
    private static int findIndexById(int id) {
        for (int i = 0; i < studentList.size(); i++) { // scan every element -> O(n)
            if (studentList.get(i).getId() == id) {
                return i;
            }
        }
        return -1; // not found
    }

    // ---------------- SORT (Bubble Sort) ----------------
    // Bubble Sort repeatedly swaps adjacent elements if they are in the wrong
    // order, "bubbling" the largest unsorted value to the end each pass.
    // Time Complexity: O(n^2) worst/average case, O(n) best case (with the
    // 'swapped' flag optimization when the list is already sorted).
    private static void sortByMarks() {
        if (studentList.isEmpty()) {
            System.out.println("No students to sort.");
            return;
        }
        int n = studentList.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (studentList.get(j).getMarks() > studentList.get(j + 1).getMarks()) {
                    // swap adjacent students
                    Student temp = studentList.get(j);
                    studentList.set(j, studentList.get(j + 1));
                    studentList.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break; // list is already sorted, stop early
        }
        operationQueue.add("SORT - by marks");
        System.out.println("Students sorted by marks (ascending):");
        viewAllStudents();
    }

    // ---------------- UPDATE ----------------
    private static void updateStudent() {
        int id = readInt("Enter Student ID to update: ");
        int index = findIndexById(id); // linear search to locate the record
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }
        Student s = studentList.get(index);
        System.out.print("Enter new Name (" + s.getName() + "): ");
        String name = sc.nextLine();
        if (!name.trim().isEmpty()) s.setName(name);

        int age = readInt("Enter new Age (" + s.getAge() + "): ");
        if (age > 0) s.setAge(age);

        System.out.print("Enter new Course (" + s.getCourse() + "): ");
        String course = sc.nextLine();
        if (!course.trim().isEmpty()) s.setCourse(course);

        double marks = readDouble("Enter new Marks (" + s.getMarks() + "): ");
        if (marks >= 0) s.setMarks(marks);

        operationQueue.add("UPDATE - ID " + id);
        System.out.println("Student details updated.");
    }

    // ---------------- DELETE ----------------
    private static void deleteStudent() {
        int id = readInt("Enter Student ID to delete: ");
        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }
        Student removed = studentList.remove(index); // ArrayList remove - O(n) due to shifting
        deletedStudentsStack.push(removed); // push onto stack for deletion history
        operationQueue.add("DELETE - ID " + id);
        System.out.println("Student deleted: " + removed);
        System.out.println("(This record was pushed onto the deleted-students stack.)");
    }

    // ---------------- QUEUE DISPLAY ----------------
    // The queue stores pending operation logs in FIFO order: the first
    // operation added is the first one removed/processed (poll()).
    private static void displayQueueAndProcess() {
        if (operationQueue.isEmpty()) {
            System.out.println("No pending operations in the queue.");
            return;
        }
        System.out.println("\n--- Waiting Queue (Pending Operations) ---");
        System.out.println("Processing operations in FIFO order:");
        while (!operationQueue.isEmpty()) {
            String op = operationQueue.poll(); // removes and returns the head of the queue
            System.out.println("Processed -> " + op);
        }
        System.out.println("All queued operations processed.");

        if (!deletedStudentsStack.isEmpty()) {
            // peek() looks at the top of the stack without removing it (LIFO)
            System.out.println("\nMost recently deleted student (Stack top): "
                    + deletedStudentsStack.peek());
        }
    }

    // ---------------- INPUT VALIDATION HELPERS ----------------
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
