package com.codegnan.corejava.controlstatements.day7;

import java.util.Scanner;

public class StudentGradeCalculator {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please Enter the Student Marks : ");
		int marks = scanner.nextInt();
		if (marks >= 90) {
			System.out.println(" A Grade");
		} else {
			if (marks >= 80) {
				System.out.println(" B Grade");
			} else {
				if (marks >= 70) {
					System.out.println(" C Grade");
				} else {
					if (marks >= 60) {
						System.out.println("D Grade");
					} else {
						if (marks >= 50) {
							System.out.println("E Grade");
						} else {
							System.out.println(" F Grade");
						}
					}
				}
			}
		}
		scanner.close();

	}

}
