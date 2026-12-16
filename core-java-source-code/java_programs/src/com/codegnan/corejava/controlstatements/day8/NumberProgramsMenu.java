package com.codegnan.corejava.controlstatements.day8;


import java.util.Scanner;

public class NumberProgramsMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        // Main Menu using while loop
        while (choice != 14) {

            System.out.println("\n========== NUMBER PROGRAMS MENU ==========");
            System.out.println("1. Multiplication Table");
            System.out.println("2. Factorial Number");
            System.out.println("3. Palindrome Number");
            System.out.println("4. Count of Digits");
            System.out.println("5. Armstrong Number");
            System.out.println("6. Reverse of a Number");
            System.out.println("7. Sum of Digits");
            System.out.println("8. Fibonacci Series");
            System.out.println("9. Prime Number");
            System.out.println("10. Strong Number");
            System.out.println("11. Perfect Number");
            System.out.println("12. GCD of Two Numbers");
            System.out.println("13. Greatest of Three Numbers");
            System.out.println("14. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // Multiplication Table

                    System.out.print("Enter a number: ");
                    int table = sc.nextInt();

                    for (int i = 1; i <= 10; i++) {
                        System.out.println(
                            table + " x " + i + " = " + (table * i)
                        );
                    }
                    break;

                case 2:
                    // Factorial Number

                    System.out.print("Enter a number: ");
                    int num1 = sc.nextInt();

                    long fact = 1;

                    for (int i = 1; i <= num1; i++) {
                        fact = fact * i;
                    }

                    System.out.println("Factorial = " + fact);
                    break;

                case 3:
                    // Palindrome Number

                    System.out.print("Enter a number: ");
                    int num2 = sc.nextInt();

                    int original = num2;
                    int reverse = 0;

                    while (num2 > 0) {
                        int rem = num2 % 10;
                        reverse = reverse * 10 + rem;
                        num2 = num2 / 10;
                    }

                    if (original == reverse) {
                        System.out.println("Palindrome Number");
                    } else {
                        System.out.println("Not a Palindrome Number");
                    }
                    break;

                case 4:
                    // Count of Digits

                    System.out.print("Enter a number: ");
                    int num3 = sc.nextInt();

                    int count = 0;

                    while (num3 != 0) {
                        num3 = num3 / 10;
                        count++;
                    }

                    System.out.println("Count of Digits = " + count);
                    break;

                case 5:
                    // Armstrong Number

                    System.out.print("Enter a number: ");
                    int num4 = sc.nextInt();

                    int temp = num4;
                    int digits = 0;
                    int sum = 0;

                    while (temp != 0) {
                        digits++;
                        temp = temp / 10;
                    }

                    temp = num4;

                    while (temp != 0) {
                        int rem = temp % 10;
                        int power = 1;

                        for (int i = 1; i <= digits; i++) {
                            power = power * rem;
                        }

                        sum = sum + power;
                        temp = temp / 10;
                    }

                    if (sum == num4) {
                        System.out.println("Armstrong Number");
                    } else {
                        System.out.println("Not an Armstrong Number");
                    }
                    break;

                case 6:
                    // Reverse of a Number

                    System.out.print("Enter a number: ");
                    int num5 = sc.nextInt();

                    int rev = 0;

                    while (num5 != 0) {
                        int rem = num5 % 10;
                        rev = rev * 10 + rem;
                        num5 = num5 / 10;
                    }

                    System.out.println("Reverse = " + rev);
                    break;

                case 7:
                    // Sum of Digits

                    System.out.print("Enter a number: ");
                    int num6 = sc.nextInt();

                    int digitSum = 0;

                    while (num6 != 0) {
                        int rem = num6 % 10;
                        digitSum = digitSum + rem;
                        num6 = num6 / 10;
                    }

                    System.out.println("Sum of Digits = " + digitSum);
                    break;

                case 8:
                    // Fibonacci Series

                    System.out.print("Enter number of terms: ");
                    int n = sc.nextInt();

                    int first = 0;
                    int second = 1;
                    int i = 1;

                    while (i <= n) {

                        System.out.print(first + " ");

                        int next = first + second;
                        first = second;
                        second = next;

                        i++;
                    }

                    System.out.println();
                    break;

                case 9:
                    // Prime Number

                    System.out.print("Enter a number: ");
                    int num7 = sc.nextInt();

                    int factors = 0;

                    for (int j = 1; j <= num7; j++) {
                        if (num7 % j == 0) {
                            factors++;
                        }
                    }

                    if (factors == 2) {
                        System.out.println("Prime Number");
                    } else {
                        System.out.println("Not a Prime Number");
                    }
                    break;

                case 10:
                    // Strong Number

                    System.out.print("Enter a number: ");
                    int num8 = sc.nextInt();

                    int originalNum = num8;
                    int strongSum = 0;

                    while (num8 != 0) {
                        int rem = num8 % 10;
                        int factorial = 1;

                        for (int j = 1; j <= rem; j++) {
                            factorial = factorial * j;
                        }

                        strongSum = strongSum + factorial;
                        num8 = num8 / 10;
                    }

                    if (strongSum == originalNum) {
                        System.out.println("Strong Number");
                    } else {
                        System.out.println("Not a Strong Number");
                    }
                    break;

                case 11:
                    // Perfect Number

                    System.out.print("Enter a number: ");
                    int num9 = sc.nextInt();

                    int perfectSum = 0;

                    for (int j = 1; j < num9; j++) {
                        if (num9 % j == 0) {
                            perfectSum = perfectSum + j;
                        }
                    }

                    if (perfectSum == num9 && num9 > 0) {
                        System.out.println("Perfect Number");
                    } else {
                        System.out.println("Not a Perfect Number");
                    }
                    break;

                case 12:
                    // GCD of Two Numbers

                    System.out.print("Enter first number: ");
                    int a = sc.nextInt();

                    System.out.print("Enter second number: ");
                    int b = sc.nextInt();

                    int gcd = 1;

                    for (int j = 1; j <= Math.min(a, b); j++) {
                        if (a % j == 0 && b % j == 0) {
                            gcd = j;
                        }
                    }

                    System.out.println("GCD = " + gcd);
                    break;

                case 13:
                    // Greatest of Three Numbers

                    System.out.print("Enter first number: ");
                    int x = sc.nextInt();

                    System.out.print("Enter second number: ");
                    int y = sc.nextInt();

                    System.out.print("Enter third number: ");
                    int z = sc.nextInt();

                    if (x >= y && x >= z) {
                        System.out.println("Greatest = " + x);
                    } else if (y >= x && y >= z) {
                        System.out.println("Greatest = " + y);
                    } else {
                        System.out.println("Greatest = " + z);
                    }
                    break;

                case 14:
                    System.out.println("Thank you! Program terminated.");
                    break;

                default:
                    System.out.println("Invalid Choice! Please try again.");
            }
        }

        sc.close();
    }
}
