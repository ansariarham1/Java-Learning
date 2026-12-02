package com.mesco.sms;

import java.util.Objects;

/**
 * A single student. Fields are private (encapsulation) and the
 * constructor refuses bad data, so an invalid Student can never exist.
 */
public class Student {

    private final int rollNo;   // final: a roll number never changes
    private String name;
    private double marks;

    public Student(int rollNo, String name, double marks) {
        if (rollNo <= 0) {
            throw new IllegalArgumentException("Roll number must be positive.");
        }
        validateName(name);
        validateMarks(marks);
        this.rollNo = rollNo;
        this.name = name.trim();
        this.marks = marks;
    }

    // ---- getters and setters ----

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name.trim();
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        validateMarks(marks);
        this.marks = marks;
    }

    /** Grade is worked out from marks, so it is a method, not a stored field. */
    public String getGrade() {
        if (marks >= 75) return "A";
        if (marks >= 60) return "B";
        if (marks >= 40) return "C";
        return "F";
    }

    // ---- validation helpers (private: only this class needs them) ----

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
    }

    private static void validateMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
    }

    // ---- Object methods ----

    /** Two students are the same student if they have the same roll number. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student other = (Student) o;
        return rollNo == other.rollNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNo);
    }

    @Override
    public String toString() {
        return String.format("Roll %-4d | %-15s | Marks: %6.2f | Grade: %s",
                rollNo, name, marks, getGrade());
    }
}
