package com.codegnan.corejava.patterns.day12;

public class PatternExample {

	public static void main(String[] args) {
		int rows=5, cols=5;
		
		// outer for loop is  i talks about rows
		for(int i=1;i<=rows;i++) {//1<5
			//inner for loop is i talks about columns
			for(int j=1;j<=cols;j++) {//0<5
				//System.out.print("* ");
				//System.out.print(i+" ");
				//System.out.print((4-i)+" ");
				//System.out.print((char)(97+i));
				//System.out.print((char)(101-i));
				System.out.print(j+" ");
				
			}
			System.out.println();
		}
	}
}
//    0  1  2 3 4--> columns
//  0 0  0  0 0 0
//  1 1  1  1 1 1
//  2 2  2  
//  3
//  4
