package com.mesco.sms;

/** Thrown when adding a student whose roll number is already taken. */
public class DuplicateStudentException extends Exception {

    public DuplicateStudentException(int rollNo) {
        super("A student with roll number " + rollNo + " already exists.");
    }
}
