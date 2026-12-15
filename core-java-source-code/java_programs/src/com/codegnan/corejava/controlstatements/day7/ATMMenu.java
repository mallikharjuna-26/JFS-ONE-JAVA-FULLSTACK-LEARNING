package com.codegnan.corejava.controlstatements.day7;

import java.util.Scanner;

public class ATMMenu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		double balance=50000.0;
		int pin=1234;
		int enteredPin;
		System.out.println("Enter Your PIN : ");
		enteredPin=scanner.nextInt();
		if(enteredPin!=pin) {
			System.out.println("Incorrect Pin Existing");
			return;
		}
		int choice;
		do {
		System.out.println("||=================================================||");
		System.out.println("||================ ATM Menu======================= ||");
		System.out.println("||================ 1. Check Balance ============== ||");
		System.out.println("||=================2. Deposit =====================||");
		System.out.println("||=================3. Withdraw =================== ||");
		System.out.println("||=================4. Exit ========================||");
		System.out.println("||=================================================||");
		System.out.println("Enter Your Choice");
		choice=scanner.nextInt();
		switch(choice) {
		case 1:
			System.out.println(" Your Account Balance is : "+balance);
			break;
		case 2:
			System.out.println("Enter Deposit Amount ");
			double deposit=scanner.nextDouble();
			if(deposit%100!=0) {
				System.out.println("Please Deposit of Multiples of 100 Rupess like 700,100");
			}else {
				if(deposit<500) {
					System.out.println(" please Deposit more than 500 rupess");
				}else {
					balance+=deposit;
					System.out.println(" Deposited $"+deposit+" amount succesfully. new Balance is "+balance);
				}
			}
			break;
		case 3:
			System.out.println("Enter withdraw Amount ");
			double withdraw=scanner.nextDouble();
			if(withdraw%100!=0) {
				System.out.println("Please withdraw  Multiples of 100 Rupess like 700,100");
			}else {
				if(withdraw<500) {
					System.out.println(" please withdraw more than 500 rupess");
				}else {
					if(withdraw>balance) {
						System.out.println(" IN Sufficinet Funds");
					}
				else {
					balance-=withdraw;
					System.out.println(" Deposited $"+ withdraw+" amount succesfully. new Balance is "+balance);
				}
				}
			}
			break;
		case 4:
			System.out.println(" Existing ");
			break;
			default:
				System.out.println("Invalid Choice Please Enter the option of 1 to 4");
		}
		}while(choice!=4);
	}

}
