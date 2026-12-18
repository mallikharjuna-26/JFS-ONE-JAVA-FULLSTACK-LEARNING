package com.codegnan.corejava.patterns.day12;

public class LeftAngleTriangleStarPattern {

	public static void main(String[] args) {
		int rows = 5, cols = 5;
		// outr for loop talks about rows
		for (int i = 1; i <= rows; i++) {
			//inner for loop is talks about columns.
			for (int j = 1; j <= i; j++) {
				//System.out.print("* ");
				//System.out.print(i+" ");
				//System.out.print((6-i)+" ");
				//System.out.print(j+" ");
				//System.out.print((6-j)+" ");
				System.out.print((char)(64+i)+" ");
			}
			System.out.println();
		}
	}

}
