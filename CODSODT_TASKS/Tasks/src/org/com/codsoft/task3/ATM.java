package org.com.codsoft.task3;

import java.util.Scanner;

public class ATM {

	Bank_Account ac;
	Scanner sc=new Scanner(System.in);
	
	ATM(Bank_Account ac){
		this.ac=ac;
	}
	
	void Show() {
		int choice;
		do {
			System.out.println();
			System.out.println("****ATM Menu!*****");
		    System.out.println();
			System.out.println("1. Check Balance");
			System.out.println("2. Deposite");
			System.out.println("3. Withdraw");
			System.out.println("4. Exit");
			System.out.println();
			System.out.println("Enter your choice:-");
			
			
			choice=sc.nextInt();
			
			switch(choice) {
			
			case 1:
				System.out.println("Current Balance:-"+ac.Check_Balance()+"Rs");
				break;
				
			case 2:
				System.out.println("Enter amount to deposite:-");
				double depo=sc.nextDouble();
				ac.Deposite(depo);
				break;
				
			case 3:
				System.out.println("Enter amount to withdraw:-");
				double wd=sc.nextDouble();
				ac.Withdraw(wd);
				break;
				
			case 4:
				System.out.println("Thank you😊!");
				break;
				
				default:
					System.out.println("Invalid choice! Try again");
			}
			
			
		}while(choice != 4);
	}

}