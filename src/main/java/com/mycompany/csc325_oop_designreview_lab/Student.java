/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Human {
    // Fields (ToDo 3)
    /** Grade Point Average — stored as a double between 0.0 and 4.0 */
    private double gpa;

    /**
     * Home/mailing address of the student.
     * Kept private here; accessed through the inherited abstract methods
     * getAddress() / setAddress() that we implement below (ToDo 2).
     */
    private String address;
    // Constructor (ToDo 6 — fixed to match Human's super constructor)
    /**
     * Constructs a Student with a name and age.
     *
     * Human's only constructor takes (String name, short age), so we cast the
     * int literal passed from MainClass to `short` here to avoid a compile error.
     *
     * @param name the student's full name
     * @param age  the student's age (widened from short inside Human)
     */
    public Student(String name, int age) {
        // ToDo 2: call Human's constructor to initialise the inherited fields
        super(name, (short) age);
    }
    // Implementations of Human's abstract methods (ToDo 2)
    /**
     * Returns the student's address.
     *
     * @return address string, or null if not yet set
     */
    @Override
    public String getAddress() {
        return address;
    }
    /**
     * Sets the student's address.
     *
     * @param address the new address
     */
    @Override
    public void setAddress(String address) {
        this.address = address;
    }
    // GPA getter and setter (ToDo 3)
    /**
     * Returns the student's GPA.
     *
     * @return gpa value between 0.0 and 4.0
     */
    public double getGpa() {
        return gpa;
    }
    /**
     * Sets the student's GPA.
     * Validates that the value is within the 0.0–4.0 range.
     *
     * @param gpa the new GPA value
     * @throws IllegalArgumentException if gpa is outside [0.0, 4.0]
     */
    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0. Received: " + gpa);
        }
        this.gpa = gpa;
    }
    // toString (ToDo 9)
    /**
     * Returns a human-readable summary of this Student.
     * Overriding toString() is a classic example of polymorphism — the JVM
     * dispatches to the most-derived version at runtime.
     *
     * @return formatted string with name, age, and GPA
     */
    @Override
    public String toString() {
        return "Student { name='" + getName() + "', age=" + getAge() + ", GPA=" + gpa + " }";
    }
}