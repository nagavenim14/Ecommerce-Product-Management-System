package Oops;
import java.util.Scanner;
abstract class BankAccount{
	private double balance=5000;
	Scanner sc=new Scanner(System.in);
	
	abstract void deposit();
	abstract void withdraw();
}
class Savingaccount extends BankAccount{
	private double balance=8000;
	
	void deposit(){
		System.out.println("enter how much amount u have to deposit in savings account: ");
		int deposit=sc.nextInt();
		
		balance+=deposit;
		System.out.println("deposited amount: "+deposit);
		System.out.println("your balance: "+balance);
		System.out.println(" ");
	}
	void withdraw() {
		System.out.println("enter how much amount u have to withdraw: ");
		double withdraw=sc.nextDouble();
		int limit=50000;
		int withdrawfee=100;
		int fee=(int) (withdraw+withdrawfee);
		System.out.println("withdraw="+withdraw+"limit="+limit);
		if(withdraw>=limit) {
			System.out.println("exceed the limit of withdrawing........");
			System.out.println("withdraw limit is 50000");
		}else if(withdraw<=balance){
			balance-=fee;
			System.out.println("withdraw amount: "+withdraw);
			System.out.println("your balance: "+balance);
		}else {
			System.out.println("insuffient balance.....");
		}
	}
}

class Checkingacc extends BankAccount{
	private double balance=9000;
	int withdrawfee=50;
	
	void deposit(){
		System.out.println("enter how much amount u have to deposit in checking account: ");
		int deposit=sc.nextInt();
		
		balance+=deposit;
		System.out.println("deposited amount: "+deposit);
		System.out.println("your balance: "+balance);
		System.out.println(" ");
	}
	void withdraw() {
		System.out.println("enter how much amount u have to withdraw from checking acc: ");
		double withdraw=sc.nextDouble();
		int limit=20000;
		int fee=(int) (withdraw+withdrawfee);
		System.out.println("withdraw="+withdraw+"limit="+limit+"checking acc balance="+balance);
		if(withdraw>=limit) {
			System.out.println("exceed the limit of withdrawing........");
			System.out.println("withdraw limit is 20000");
		}else if(withdraw<=balance){
			balance-=fee;
			System.out.println("withdraw amount: "+withdraw);
			System.out.println("your balance: "+balance);
		}else {
			System.out.println("insuffient balance.....");
		}
	}
}
public class Bank_poly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your choice");
		System.out.println("1.saving account");
		System.out.println("2.checking account");
		
		int choice=sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println("saving account");
			Savingaccount c=new Savingaccount();
			c.deposit();
			c.withdraw();
			
			break;
			
		case 2:
			System.out.println("checking account");
			Checkingacc b=new Checkingacc();
			b.deposit();
			b.withdraw();
			break;
			
		default:
			System.out.println("invalid choice");
		}
		
		
	}

}
