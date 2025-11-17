package org.com.codsoft.task3;

public class Bank_Account {
	
	private double balance;
	
	Bank_Account(double init_Bal){
		this.balance=init_Bal;
	}
	
	void Deposite(double amount) {
		if(amount > 0) {
			balance = balance + amount;
			System.out.println("Amount deposite successfully!!");
		}else {
			System.out.println("Enter valid amount!");
		}
	}
	
	void Withdraw(double amount) {
		
		if(amount > 0 && amount <= balance) {
			balance = balance - amount;
			System.out.println("Amount withdrawn successfully!!");
		}
		else if(amount > balance) {
			System.out.println("InsuSfficiant Balance!");
		}
		else {
			System.out.println("Enter valid amount!");
		}
	}
	
	double Check_Balance() {
		return balance;
		
	}

}