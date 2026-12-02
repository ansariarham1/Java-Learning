package com.mesco.sms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds all students and does the work. It never reads input or prints
 * anything: that is Main's job. One class, one responsibility.
 */
public class StudentManager {

    // Key = roll number, value = Student. LinkedHashMap keeps insertion order.
    private final Map<Integer, Student> students = new LinkedHashMap<>();

    public void addStudent(Student student) throws DuplicateStudentException {
        if (students.containsKey(student.getRollNo())) {
            throw new DuplicateStudentException(student.getRollNo());
        }
        students.put(student.getRollNo(), student);
    }

    public Student findStudent(int rollNo) throws StudentNotFoundException {
        Student student = students.get(rollNo);
        if (student == null) {
            throw new StudentNotFoundException(rollNo);
        }
        return student;
    }

    public void removeStudent(int rollNo) throws StudentNotFoundException {
        findStudent(rollNo);          // throws if missing
        students.remove(rollNo);
    }

    public void updateMarks(int rollNo, double newMarks) throws StudentNotFoundException {
        Student student = findStudent(rollNo);
        student.setMarks(newMarks);   // setter validates the marks
    }

    /** Returns a copy, so outside code cannot change our internal map. */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    /** Highest marks first. */
    public List<Student> getRankedStudents() {
        List<Student> ranked = getAllStudents();
        ranked.sort(Comparator.comparingDouble(Student::getMarks).reversed());
        return ranked;
    }

    /** Returns null if there are no students yet. */
    public Student getTopper() {
        Student topper = null;
        for (Student s : students.values()) {
            if (topper == null || s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }
        return topper;
    }

    public double getAverageMarks() {
        if (students.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Student s : students.values()) {
            total += s.getMarks();
        }
        return total / students.size();
    }

    public int getCount() {
        return students.size();
    }
}
