package com.codegnan.fundmentals;

import java.util.Scanner;

public class TriangleAreaCalculator {
	public static void main(String[] args) {
		// Create a Scanner object to read input from the user
		Scanner scanner = new Scanner(System.in);

		// Prompt the user to enter the base of the triangle
		System.out.print("Enter the base of the triangle (in meters): ");
		double base = scanner.nextDouble(); // Read the base input

		// Prompt the user to enter the height of the triangle
		System.out.print("Enter the height of the triangle (in meters): ");
		double height = scanner.nextDouble(); // Read the height input

		// Calculate the area of the triangle
		double area = 0.5 * base * height;

		// Display the calculated area
		System.out.println("Area of the triangle with base " + base + " meters and height " + height + " meters is: "
				+ area + " square meters");

		// Close the Scanner object to release resources
		scanner.close();
	}
}
