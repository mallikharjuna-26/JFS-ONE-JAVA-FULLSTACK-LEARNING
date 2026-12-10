package com.codegnan.fundmentals;

import java.util.Scanner;

public class SumCalculator {
	public static void main(String[] args) {
		// Creating a Scanner object to read user input
		Scanner scanner = new Scanner(System.in);

		// Prompting the user to enter the first integer
		System.out.print("Enter the first integer: ");
		int num1 = scanner.nextInt(); // Reading the first integer input

		// Prompting the user to enter the second integer
		System.out.print("Enter the second integer: ");
		int num2 = scanner.nextInt(); // Reading the second integer input

		// Calculating the sum of the two integers
		int result = num1 + num2;

		// Displaying the result
		System.out.println("Sum of " + num1 + " and " + num2 + " is " + result);

		// Closing the scanner
		scanner.close();
	}
}
