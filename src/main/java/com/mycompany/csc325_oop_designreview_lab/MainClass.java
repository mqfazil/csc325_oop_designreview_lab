/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

	public static void main(String[] args) {
		// ToDo 5 & 6: Fixed variable declarations and constructor calls.
		// Create a Freshman: name = "James", age = 20, credits = 12
		// (Freshman → Student → Human inheritance chain)
		Freshman std1 = new Freshman("James", 20, 12);

		// Create a Senior: name = "John", age = 30, credits = 90
		// Senior enforces >= 85 credits internally (ToDo 8)
		Senior std2 = new Senior("John", 30, 90);

		// ToDo 12: Use Scanner to read each student's GPA from the user.
		// setGpa() is inherited from Student and validates the 0.0–4.0 range.

		Scanner scanner = new Scanner(System.in);

		// Prompt for std1 (Freshman) GPA
		System.out.print("Enter GPA for " + std1.getName() + " (Freshman): ");
		double gpa1 = scanner.nextDouble();
		std1.setGpa(gpa1);   // encapsulated setter on Student

		// Prompt for std2 (Senior) GPA
		System.out.print("Enter GPA for " + std2.getName() + " (Senior): ");
		double gpa2 = scanner.nextDouble();
		std2.setGpa(gpa2);   // same setter — polymorphic reuse

		scanner.close();

		// Print output.
		// System.out.println calls toString() on each object.
		// Because toString() is overridden in both Freshman and Senior,
		// Java dispatches to the correct version at runtime — this is
		// runtime polymorphism (dynamic dispatch).

		System.out.println();          // blank line for readability
		System.out.println(std1);      // calls Freshman.toString()   (ToDo 10)
		System.out.println(std2);      // calls Senior.toString()     (ToDo 11)
	}
}