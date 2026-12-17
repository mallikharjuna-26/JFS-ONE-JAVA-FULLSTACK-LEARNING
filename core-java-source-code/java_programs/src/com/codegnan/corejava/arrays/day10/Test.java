package com.codegnan.corejava.arrays.day10;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter the Array Size");
	int size=scanner.nextInt();
	int[] numbers=new int[size];
	
	System.out.println("Enter elements in an array ");
	for(int i=0;i<size;i++) {
		numbers[i]=scanner.nextInt();//10 20 10 30 10 50 10
	}
	
	int count=0;
	int target=10;
	for(int i=0;i<numbers.length;i++) {//6;6<7
		if(numbers[i]==target) {//10==10
			count++;//4
		}
	}
	System.out.println("count occurences of a given number : "+target+" is "+count);
	
	/*System.out.println("sum of elements in an array");
	int sum=0;
	for(int i=0;i<numbers.length;i++) {// i=4;4<5;
		sum+=numbers[i];//100+50->150
	}
	double average=sum/numbers.length;
	System.out.println("The sum of elements in an Array : "+sum);
	System.out.println("Average elements in an array is : "+average);*/
	}
}

// sum of elements in an array 10,20,30,40,50-->150
// finding average array elements.
// count occurence of a element in an array   {10,20,30,10,15,10,30} 10->3
// sum of even and odd number elements in an array

// {10,20,30,10,15,10,30} 10->3 count occurences of each element in an array.
// 10 occurs in in 3 times
// 20 occurences in 1 time 
// 30 occurences in 2 times
//15 occurences in 1 time


