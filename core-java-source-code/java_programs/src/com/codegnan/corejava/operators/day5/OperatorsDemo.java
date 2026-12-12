
package com.codegnan.corejava.operators.day5;

import java.util.Scanner;

public class OperatorsDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Arithmetic Operators

        System.out.println("===== Arithmetic Operators =====");

        int a = 20;
        int b = 10;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Arithmetic using doubles

        double da = 10.5;
        double db = 2.5;

        System.out.println("\nFloating Point Arithmetic");

        System.out.println("Addition: " + (da + db));
        System.out.println("Subtraction: " + (da - db));
        System.out.println("Multiplication: " + (da * db));
        System.out.println("Division: " + (da / db));

        // Division by zero

        System.out.println("\nDivision by Zero");

        System.out.println(10.0 / 0);   // Infinity
        System.out.println(-10.0 / 0);  // -Infinity
        System.out.println(0.0 / 0);    // NaN

        // System.out.println(10 / 0);  // ArithmeticException
        // System.out.println(0 / 0);   // ArithmeticException

        // 2. String Concatenation Operator

        System.out.println("\n===== String Concatenation =====");

        int x = 10;
        int y = 20;
        int z = 30;

        String name = "Java";

        System.out.println(x + y + z + name);
        System.out.println(y + z + name + x);
        System.out.println(z + name + x + y);
        System.out.println(name + x + y + z);

        // 3. Relational Operators

        System.out.println("\n===== Relational Operators =====");

        int num1 = 10;
        int num2 = 20;

        System.out.println("Equal: " + (num1 == num2));
        System.out.println("Not Equal: " + (num1 != num2));
        System.out.println("Greater Than: " + (num1 > num2));
        System.out.println("Less Than: " + (num1 < num2));
        System.out.println("Greater Than or Equal: " + (num1 >= num2));
        System.out.println("Less Than or Equal: " + (num1 <= num2));

        // 4. Logical Operators

        System.out.println("\n===== Logical Operators =====");

        System.out.println((6 > 3) && (8 > 6));  // true
        System.out.println((6 > 3) && (8 < 6));  // false

        System.out.println((6 < 3) || (8 > 6));  // true
        System.out.println((6 > 3) || (8 < 6));  // true
        System.out.println((6 < 3) || (8 < 6));  // false

        System.out.println(!(6 == 3));           // true
        System.out.println(!(6 > 3));            // false

        // 5. Increment and Decrement Operators

        System.out.println("\n===== Increment and Decrement =====");

        int p = 1;
        int q = 2;

        int r;
        int s;

        r = ++q;  // Pre-increment
        s = p++;  // Post-increment

        r++;

        System.out.println("p = " + p);
        System.out.println("q = " + q);
        System.out.println("r = " + r);
        System.out.println("s = " + s);

        int m = 10;

        int n = --m;

        System.out.println("m = " + m);
        System.out.println("n = " + n);

        // 6. Bitwise Operators

        System.out.println("\n===== Bitwise Operators =====");

        int first = 10;
        int second = 2;

        System.out.println("Bitwise AND: " + (first & second));
        System.out.println("Bitwise OR: " + (first | second));
        System.out.println("Bitwise XOR: " + (first ^ second));
        System.out.println("Bitwise Complement: " + (~first));

        // Boolean Bitwise Operators

        System.out.println(true & true);
        System.out.println(true | false);
        System.out.println(true ^ false);

        // 7. Shift Operators

        System.out.println("\n===== Shift Operators =====");

        int value = 8;

        System.out.println("Left Shift: " + (value << 1));
        System.out.println("Right Shift: " + (value >> 1));
        System.out.println("Unsigned Right Shift: " + (value >>> 1));

        // 8. Ternary Operator

        System.out.println("\n===== Ternary Operator =====");

        System.out.print("Enter a Number: ");

        int number = scanner.nextInt();

        String result = (number % 2 == 0) ? "Even" : "Odd";

        System.out.println("Result: " + result);

        // Positive or Negative

        String check = (number >= 0) ? "Positive" : "Negative";

        System.out.println(check);

        // Biggest of Two Numbers

        int biggest = (num1 > num2) ? num1 : num2;

        System.out.println("Biggest Number: " + biggest);

        scanner.close();
    }
}
