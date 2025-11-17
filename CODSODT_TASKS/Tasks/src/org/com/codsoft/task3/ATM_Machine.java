package org.com.codsoft.task3;

import java.util.Scanner;

public class ATM_Machine {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter initial balance: Rs");
		double balance=s.nextDouble();
		
		Bank_Account my_AC=new Bank_Account(balance);
		ATM a= new ATM(my_AC);
		
		a.Show();
		s.close();
	}

}