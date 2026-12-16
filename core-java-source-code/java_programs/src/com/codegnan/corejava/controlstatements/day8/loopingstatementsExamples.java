package com.codegnan.corejava.controlstatements.day8;

import java.util.Scanner;

public class loopingstatementsExamples {

	public static void main(String[] args) {
		// print 1 to n numbers.
		// print even numbers
		// print odd numbers
		// while loop.
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		int n = scanner.nextInt();//20
		for(int i=1;i<=n;i+=2) {
			if(i==5) {
				continue;
			}
			System.out.println(i);//1 3 
		}
		scanner.close();
	}

}

// print the table
// factorial number
// palindrome number
//count of digits in a program
// armstrong number
// reverse of a number.
// sum of digits
//fibanocii series



