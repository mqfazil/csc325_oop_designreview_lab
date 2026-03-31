package com.mycompany.csc325_oop_designreview_lab;

public class Freshman extends Student {
    // Fields
    /** Number of credits the freshman has earned so far. */
    private int credits;
    // Constructor
    /**
     * Constructs a Freshman with a name, age, and current credit count.
     *
     * @param name    the student's full name
     * @param age     the student's age
     * @param credits number of credits earned (typically 0–29 for a freshman)
     */
    public Freshman(String name, int age, int credits) {
        // Delegate name and age up to Student (which in turn calls Human)
        super(name, age);
        this.credits = credits;
    }
    // Getter and Setter
    /**
     * Returns the number of credits the freshman has earned.
     *
     * @return credit count
     */
    public int getCredits() {
        return credits;
    }
    /**
     * Sets the number of earned credits.
     *
     * @param credits the updated credit count (must be >= 0)
     */
    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }
    // toString (ToDo 10)
    /**
     * Returns a human-readable summary of this Freshman.
     * Polymorphism at work: when a Freshman object is printed, Java
     * dispatches to this version, not Student's.
     *
     * @return formatted string with name, age, GPA, and credits
     */
    @Override
    public String toString() {
        return "Freshman { name='" + getName() + "', age=" + getAge()
                + ", GPA=" + getGpa() + ", credits=" + credits + " }";
    }
}