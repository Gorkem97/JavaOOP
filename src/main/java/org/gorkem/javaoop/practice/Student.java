package org.gorkem.javaoop.practice;

public class Student {

    private final int id;
    private final String firstName;
    private final String lastName;
    private final double gpa;

    public Student(String firstName) {
        this(0, firstName, "", 0.0);
    }

    public Student(int id, String firstName, String lastName, double gpa) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return id + ": " + firstName + " " + lastName + " (" + gpa + ")";
    }
}
