package com.mycompany.csc325_oop_designreview_lab;

public class Senior extends Student {
    // Constants
    /** Minimum credits required to be classified as a Senior (ToDo 8). */
    public static final int MINIMUM_CREDITS = 85;
    // Fields
    /** Total credits the senior has earned (must be >= MINIMUM_CREDITS). */
    private int credits;
    // Constructor
    /**
     * Constructs a Senior with a name, age, and credit count.
     *
     * @param name    the student's full name
     * @param age     the student's age
     * @param credits number of credits earned — must be >= 85 (ToDo 8)
     * @throws IllegalArgumentException if credits fall below the minimum
     */
    public Senior(String name, int age, int credits) {
        // Delegate name and age up to Student (which in turn calls Human)
        super(name, age);

        // Enforce the 85-credit minimum before assigning (ToDo 8)
        if (credits < MINIMUM_CREDITS) {
            throw new IllegalArgumentException(
                    "A Senior must have at least " + MINIMUM_CREDITS + " credits. "
                            + "Provided: " + credits);
        }
        this.credits = credits;
    }
    // Getter and Setter
    /**
     * Returns the number of credits the senior has earned.
     *
     * @return credit count
     */
    public int getCredits() {
        return credits;
    }
    /**
     * Sets the number of earned credits.
     * Enforces the 85-credit minimum on every update.
     *
     * @param credits the updated credit count (must be >= MINIMUM_CREDITS)
     * @throws IllegalArgumentException if credits fall below the minimum
     */
    public void setCredits(int credits) {
        if (credits < MINIMUM_CREDITS) {
            throw new IllegalArgumentException(
                    "Credits must be at least " + MINIMUM_CREDITS + " for a Senior.");
        }
        this.credits = credits;
    }
    // toString (ToDo 11)
    /**
     * Returns a human-readable summary of this Senior.
     * Polymorphism at work: when a Senior object is printed, Java dispatches
     * to this version, not Student's or Freshman's.
     *
     * @return formatted string with name, age, GPA, and credits
     */
    @Override
    public String toString() {
        return "Senior { name='" + getName() + "', age=" + getAge()
                + ", GPA=" + getGpa() + ", credits=" + credits + " }";
    }
}