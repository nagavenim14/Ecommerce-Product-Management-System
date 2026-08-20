package Programs;

import java.util.Scanner;

public class Bank {
	double balance;
	public void balance(double amount) {
		balance=amount;
	}
	Scanner sc=new Scanner(System.in);
	
	
	public void deposit() {
		System.out.println("enter how much amount u have to deposit: ");
		double deposit=sc.nextDouble();
		balance+=deposit;
		//balance=deposit;
		System.out.println("Deposit amount: " +deposit);
		System.out.println("balance: "+balance);
		System.out.println(" ");
	}
	
	public void withdraw() {
		double amount;
		System.out.println("enter how much amount u have to withdraw: ");
		int withdraw=sc.nextInt();
		if(balance>=withdraw) {
			balance-=withdraw;
			System.out.println("withdraw amount: "+withdraw);
			System.out.println("balance: "+balance);
		}else {
			System.out.println("insufficient balance");
			System.out.println("your balance: "+balance);
		}
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank d=new Bank();
		d.balance(10000);
		d.deposit();
		d.withdraw();
	}

}
