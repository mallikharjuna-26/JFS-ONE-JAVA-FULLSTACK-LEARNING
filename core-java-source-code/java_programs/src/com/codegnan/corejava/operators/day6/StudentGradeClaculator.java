package com.codegnan.corejava.operators.day6;

import java.util.Scanner;

public class StudentGradeClaculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Student Marks : ");
		int marks = scanner.nextInt();
		char grade = (marks >= 90) ? 'A'
				: (marks >= 80&&marks<=89) ? 'B' : 
					(marks >= 70) ? 'C' :
						(marks >= 60) ? 'D' :
							(marks >= 50) ? 'E' : 'F';
		System.out.println("Student Grade : " + grade);
		scanner.close();
	}

}
