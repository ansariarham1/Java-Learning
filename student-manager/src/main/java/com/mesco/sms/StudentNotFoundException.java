package com.mesco.sms;

/** Thrown when a roll number does not exist. Checked: callers must handle it. */
public class StudentNotFoundException extends Exception {

    public StudentNotFoundException(int rollNo) {
        super("No student found with roll number " + rollNo + ".");
    }
}
