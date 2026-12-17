package com.codegnan.corejava.arrays.day11;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		/*int[][] a = { { 10, 20, 30 }, { 40, 50 } };
		System.out.println("Print the elements in for loop");
		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println("Using enhanced for loop");
		for(int[] row:a) {
			for(int element:row) {
				System.out.print(element+" ");
			}
			System.out.println();
		}
		// int[][][] a = { { { 10, 20, 30 }, { 40, 50 } }, { { 60 }, { 70, 80 }, { 90,
		// 100, 110 } } };*/
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Number of Rows : ");
		int rows=scanner.nextInt();
		System.out.println("Enter Number of Columns : ");
		int cols=scanner.nextInt();
		int[][] a=new int[rows][cols];
		System.out.println("Enter the Array elements ");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				System.out.print("enter  elements at : "+i+" row  and "+j+" column : ");
				//System.out.println("enter element at inde")
				a[i][j]=scanner.nextInt();
			}
			System.out.println();
		}
		System.out.println("Print the elements in an Array : ");
		for(int[] rows1:a) {
			for(int element:rows1) {
				System.out.print(element+" ");
			}
			System.out.println();
			
		}
		

	}

}
