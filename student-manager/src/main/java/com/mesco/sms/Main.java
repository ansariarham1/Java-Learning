package com.mesco.sms;

import java.util.List;
import java.util.Scanner;

/** Console menu. Reads input, calls StudentManager, prints results. */
public class Main {

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                switch (choice) {
                    case 1 -> addStudent(scanner, manager);
                    case 2 -> viewAll(manager);
                    case 3 -> searchStudent(scanner, manager);
                    case 4 -> updateMarks(scanner, manager);
                    case 5 -> deleteStudent(scanner, manager);
                    case 6 -> showSummary(manager);
                    case 0 -> running = false;
                    default -> System.out.println("Please choose a number from the menu.");
                }
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Student Manager =====");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search by roll number");
        System.out.println("4. Update marks");
        System.out.println("5. Delete student");
        System.out.println("6. Topper and average");
        System.out.println("0. Exit");
    }

    // ---- menu actions ----

    private static void addStudent(Scanner scanner, StudentManager manager) {
        int rollNo = readInt(scanner, "Roll number: ");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        double marks = readDouble(scanner, "Marks (0-100): ");

        try {
            manager.addStudent(new Student(rollNo, name, marks));
            System.out.println("Student added.");
        } catch (IllegalArgumentException | DuplicateStudentException e) {
            System.out.println("Could not add student: " + e.getMessage());
        }
    }

    private static void viewAll(StudentManager manager) {
        List<Student> all = manager.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Student s : all) {
            System.out.println(s);
        }
    }

    private static void searchStudent(Scanner scanner, StudentManager manager) {
        int rollNo = readInt(scanner, "Roll number to search: ");
        try {
            System.out.println(manager.findStudent(rollNo));
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateMarks(Scanner scanner, StudentManager manager) {
        int rollNo = readInt(scanner, "Roll number: ");
        double marks = readDouble(scanner, "New marks (0-100): ");
        try {
            manager.updateMarks(rollNo, marks);
            System.out.println("Marks updated.");
        } catch (StudentNotFoundException | IllegalArgumentException e) {
            System.out.println("Could not update: " + e.getMessage());
        }
    }

    private static void deleteStudent(Scanner scanner, StudentManager manager) {
        int rollNo = readInt(scanner, "Roll number to delete: ");
        try {
            manager.removeStudent(rollNo);
            System.out.println("Student deleted.");
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void showSummary(StudentManager manager) {
        Student topper = manager.getTopper();
        if (topper == null) {
            System.out.println("No students yet.");
            return;
        }
        System.out.println("Total students: " + manager.getCount());
        System.out.println("Topper: " + topper);
        System.out.printf("Class average: %.2f%n", manager.getAverageMarks());
        System.out.println("--- Ranking ---");
        for (Student s : manager.getRankedStudents()) {
            System.out.println(s);
        }
    }

    // ---- safe input helpers: keep asking until the user types a valid number ----

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number. Try again.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Try again.");
            }
        }
    }
}
