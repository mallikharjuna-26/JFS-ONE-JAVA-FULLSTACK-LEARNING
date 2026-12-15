package com.codegnan.corejava.controlstatements.day7;

import java.util.Scanner;

public class IfElseExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		/*System.out.println("Enter The Marks : ");
		int marks = scanner.nextInt();// 50
		if (marks >= 35) {
			System.out.println("Student is passed in exam");
		} else {
			System.out.println("Student is Failed in exam");
		}*/
		
		System.out.println("Enter withdraw amount : ");
		double withdrawAmount=scanner.nextDouble();
		double accountBalance=1000.0;
		if(withdrawAmount<=accountBalance) {
			accountBalance-=withdrawAmount;
			System.out.println(withdrawAmount+" withdraw succesfully."
					+ " remaining balanace is "+accountBalance);
			
			
		}else {
			System.out.println("Insufficient Funds");
		}
		scanner.close();

	}

}
